package extremeludo.view;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import extremeludo.model.*;


public class View extends InputAdapter implements Disposable, ModelObserver {
    public static final int VIEW_BORDER = 800;

    private final Model model;

    private OrthographicCamera camera;
    private FitViewport viewport;
    private ShapeRenderer shapes;
    private SpriteBatch sprites;
    private final BitmapFont font;

    private final Palette palette;
    private DieView die;
    private List<PieceView> pieces;
    private List<ViewObserver> observers;

    private float radius;
    private final float borderThickness;
    private final float connectionThickness;

    // Context Button
    private final float BUTTONX = 240;
    private final float BUTTONY = 80;
    private final float BUTTONRADIUS = 60;
    private final String ROLL_TEXT = "Roll";
    private final String END_TURN_TEXT = "End Turn";

    protected ContextDependantButton contextButton;

    public View(Model model) {
        this.model = model;
        model.registerObserver(this);

        camera = new OrthographicCamera();
        viewport = new FitViewport(VIEW_BORDER, VIEW_BORDER, camera);
        shapes = new ShapeRenderer();
        sprites = new SpriteBatch();
        font = new BitmapFont();

        contextButton = new ContextDependantButton(BUTTONX, BUTTONY, BUTTONRADIUS, ROLL_TEXT);

        palette = new PaletteBuilder().build();
        contextButton.setColor(palette.getPlayerColor(PlayerId.P1));

        die = new DieView();
        pieces = new ArrayList<>();
        observers = new ArrayList<>();

        // TODO: refactor into a board or tile view
        radius = getSpacing()/3;
        borderThickness = 4;
        connectionThickness = 7;

        createPieceViews();
    }

    // Convert from Board space to Screen space
    public static float getScreenX(int x) {
        return (x + 1) * getSpacing();
    }

    // Convert from Board space to Screen space
    public static float getScreenY(int y) {
        return VIEW_BORDER - (y + 1) * getSpacing();
    }

    // Convert from Screen space to Board space
    public static int getBoardX(float screenX) { return Math.round(screenX / getSpacing()) - 1; }

    // Convert from Screen space to Board space
    public static int getBoardY(float screenY) {
        return Math.round((VIEW_BORDER - screenY) / getSpacing()) - 1;
    }

    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    public void update() {
        ScreenUtils.clear(0.867f, 0.733f, 0.533f, 1);
        viewport.apply();

        radius = getSpacing()/3;
        Board board = model.getBoard();

        shapes.setProjectionMatrix(camera.combined);
        shapes.begin(ShapeRenderer.ShapeType.Filled);

        // TODO: refactor into a Tile view
        // Draw the connections between Tiles
        for (Tile tile : board.getTiles()) {
            for (Tile next : tile.getNext()) {

                if(tile.isHome() || next.isHome()) continue;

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

        contextButton.draw(shapes);

        die.display(shapes);

        shapes.end();

        font.setColor(Color.BLACK);
        font.getData().setScale(2f);
        sprites.setProjectionMatrix(camera.combined);
        sprites.begin();

        contextButton.drawButtonText(sprites, font);
        die.drawResultText(sprites, font);

        sprites.end();
    }

    @Override
    public void dispose() {
        shapes.dispose();
        sprites.dispose();
        font.dispose();
    }

    public void registerViewObserver(ViewObserver observer) { observers.add(observer); }

    @Override
    public void onDieRoll(PlayerId player, int result) {
        die.diceStartRolling(result);
        contextButton.disable();
        contextButton.setLabel(END_TURN_TEXT);
    }

    @Override
    public void onTurnStart(PlayerId player) {
        contextButton.setColor(palette.getPlayerColor(player));
        contextButton.setLabel(ROLL_TEXT);
    }

    @Override
    public void onTurnEnd() {
        contextButton.enable();
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (button != Input.Buttons.LEFT) return false;

        // Convert from Gdx Screen space to 2D world space
        Vector2 tmp = new Vector2();
        viewport.unproject(tmp.set(screenX, screenY));
        screenX = (int)tmp.x;
        screenY = (int)tmp.y;

        pieces.removeIf(PieceView::isDespawned);

        for (PieceView piece : pieces) {
            if (piece.isOverlapping(screenX, screenY)) {
                for (ViewObserver observer : observers) observer.onPieceClick(piece.getModel());
                return true;
            }
        }
        Tile tile = model.getBoard().getTile(getBoardX(screenX), getBoardY(screenY));
        if (tile != null && isTileOverlapping(tile, screenX, screenY)) {
            for (ViewObserver observer : observers) observer.onTileClick(tile);
            return true;
        }

        if (isButtonOverlapping(screenX, screenY)) {
            for (ViewObserver observer : observers) observer.onButtonClick();
        }
        return false;
    }

    private void createPieceViews() {
        for (Piece piece : model.getBoard().getPieces()) {
            pieces.add(new PieceView(this, piece, palette.getPlayerColor(piece.getOwner())));
        }
    }

    // TODO: refactor into a tile view
    private boolean isTileOverlapping(Tile tile, float screenX, float screenY) {
        float x = getScreenX(tile.getX());
        float y = getScreenY(tile.getY());
        return (x - screenX) * (x - screenX) + (y - screenY) * (y - screenY) <= radius * radius;
    }

    private boolean isButtonOverlapping(int screenX, int screenY) {
        return contextButton.isOverlapping(screenX, screenY);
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

    private static float getSpacing() { return VIEW_BORDER / (float)(Board.HEIGHT + 1); }
}
