package extremeludo.view;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.ScreenUtils;

import extremeludo.model.Board;
import extremeludo.model.Model;
import extremeludo.model.ModelObserver;
import extremeludo.model.Piece;
import extremeludo.model.PlayerId;
import extremeludo.model.Tile;


public class View extends InputAdapter implements Disposable, ModelObserver {
    private final Model model;

    private final Palette palette;
    private ShapeRenderer shapes;
    private SpriteBatch sprites;
    private DieView die;
    private List<PieceView> pieces;
    private List<ViewObserver> observers;
    private final float radius;
    private final float borderThickness;
    private final float connectionThickness;

    public View(Model model) {
        this.model = model;
        palette = new PaletteBuilder().build();
        shapes = new ShapeRenderer();
        sprites = new SpriteBatch();
        die = new DieView();
        pieces = new ArrayList<>();
        observers = new ArrayList<>();
        radius = getSpacing()/3;
        borderThickness = 4;
        connectionThickness = 7;
        model.registerObserver(this);
    }

    // Convert from Board space to Screen space
    public static float getScreenX(int x) {
        return (x + 1) * getSpacing();
    }

    // Convert from Board space to Screen space
    public static float getScreenY(int y) {
        return Gdx.graphics.getHeight() - (y + 1) * getSpacing();
    }

    // Convert from Screen space to Board space
    public static int getBoardX(float screenX) { return Math.round(screenX / getSpacing()) - 1; }

    // Convert from Screen space to Board space
    public static int getBoardY(float screenY) {
        return Math.round((Gdx.graphics.getHeight() - screenY) / getSpacing()) - 1;
    }

    public void update() {
        ScreenUtils.clear(0.867f, 0.733f, 0.533f, 1);
        Board board = model.getBoard();

        shapes.begin(ShapeRenderer.ShapeType.Filled);

        // TODO: refactor into a Tile view
        // Draw the connections between Tiles
        for (Tile tile : board.getTiles()) {
            for (Tile next : tile.getNext()) {

                if(tile.isHome()|| next.isHome()) continue;

                shapes.setColor(Color.BLACK);
                shapes.rectLine(getScreenX(tile.getX()), getScreenY(tile.getY()),
                                getScreenX(next.getX()), getScreenY(next.getY()), connectionThickness);
            }
        }

        // Draw Circles representing Tiles, with an outline
        for (Tile tile : board.getTiles()) {
            float screenX = getScreenX(tile.getX());
            float screenY = getScreenY(tile.getY());
            shapes.setColor(Color.BLACK);
            shapes.circle(screenX, screenY, radius + borderThickness);
            shapes.setColor(inferTileColor(tile));
            shapes.circle(screenX, screenY, radius);
        }

        pieces.removeIf(PieceView::isDespawned);

        for (PieceView piece : pieces) { piece.display(shapes); }

        die.display(shapes);

        shapes.end();

        sprites.begin();
        die.display(sprites);
        sprites.end();
    }

    @Override
    public void dispose() {
        shapes.dispose();
        die.dispose();
        sprites.dispose();
    }

    public void registerViewObserver(ViewObserver observer) { observers.add(observer); }

    @Override
    public void onPieceSpawn(Piece piece) {
        pieces.add(new PieceView(piece, palette.getPlayerColor(piece.getOwner())));
    }

    @Override
    public void onDieRoll(PlayerId player, int result) {
        die.diceStartRolling(result);
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (button != Input.Buttons.LEFT) return false;

        // Convert from Gdx Screen space to 2D world space
        screenY = Gdx.graphics.getHeight() - screenY;

        pieces.removeIf(PieceView::isDespawned);

        for (PieceView piece : pieces) {
            if (piece.isOverlapping(screenX, screenY)) {
                for (ViewObserver listener : observers) listener.onPieceClick(piece.getModel());
                return true;
            }
        }
        Tile tile = model.getBoard().getTile(getBoardX(screenX), getBoardY(screenY));
        if (tile != null && isTileOverlapping(tile, screenX, screenY)) {
            for (ViewObserver observer : observers) observer.onTileClick(tile);
            return true;
        }

        if (die.isOverlappingRollButton(screenX, screenY)) {
            for (ViewObserver observer : observers) observer.onRollButtonClick();
        }
        return false;
    }

    // TODO: refactor into a tile view
    private boolean isTileOverlapping(Tile tile, float screenX, float screenY) {
        float x = getScreenX(tile.getX());
        float y = getScreenY(tile.getY());
        return (x - screenX) * (x - screenX) + (y - screenY) * (y - screenY) <= radius * radius;
    }

    // TODO: refactor into palette
    private Color inferTileColor(Tile tile) {
        switch (tile.getType()) {
            case P1_START -> {
                return new Color(1f, 0.6f, 0.6f, 1f);
            }
            case P1_EXCLUSIVE -> {
                return Color.RED;
            }
            case P1_HOME -> {
                return Color.RED;
            }
            case P2_START -> {
                return new Color(0.4f, 0.4f, 1f, 1f);
            }
            case P2_EXCLUSIVE -> {
                return Color.BLUE;
            }
            case P2_HOME -> {
                return Color.BLUE;
            }
            case P3_START -> {
                return new Color(0.4f, 1f, 0.4f, 1f);
            }
            case P3_EXCLUSIVE -> {
                return Color.GREEN;
            }
            case P3_HOME -> {
                return Color.GREEN;
            }
            case P4_START -> {
                return new Color(1f, 1f, 0.4f, 1f);
            }
            case P4_EXCLUSIVE -> {
                return Color.YELLOW;
            }
            case P4_HOME -> {
                return Color.YELLOW;
            }
            case GOAL -> {
                return Color.BLACK;
            }
            default -> {
                return Color.WHITE;
            }
        }
    }

    private static float getSpacing() { return Gdx.graphics.getHeight()/(float)(Board.HEIGHT + 1); }
}
