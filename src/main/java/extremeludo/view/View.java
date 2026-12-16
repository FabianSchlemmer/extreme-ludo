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
    private List<TileView> tiles;
    private List<PieceView> pieces;
    private List<ViewObserver> observers;

    // Context Button
    private final float BUTTONX = 240;
    private final float BUTTONY = 80;
    private final float BUTTONRADIUS = 60;
    private final String ROLL_TEXT = "Roll";
    private final String END_TURN_TEXT = "End Turn";

    private final float connectionThickness = 7;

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
        contextButton.setColor(palette.getPrimaryPlayerColor(PlayerId.P1));

        die = new DieView();
        tiles = new ArrayList<>();
        pieces = new ArrayList<>();
        observers = new ArrayList<>();

        createTileViews();
        createPieceViews();
    }

    // Convert from Board space to Screen space
    public float getScreenX(int x) {
        return (x + 1) * getSpacing();
    }

    // Convert from Board space to Screen space
    public float getScreenY(int y) {
        return VIEW_BORDER - (y + 1) * getSpacing();
    }

    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    public void update() {
        ScreenUtils.clear(0.867f, 0.733f, 0.533f, 1);
        viewport.apply();

        Board board = model.getBoard();

        shapes.setProjectionMatrix(camera.combined);
        shapes.begin(ShapeRenderer.ShapeType.Filled);

        // TODO: refactor into a Board view
        // Draw the connections between Tiles
        for (Tile tile : board.getTiles()) {
            for (Tile next : tile.getNext()) {

                if(tile.isHome() || next.isHome()) continue;

                shapes.setColor(Color.BLACK);
                shapes.rectLine(getScreenX(tile.getX()), getScreenY(tile.getY()),
                                getScreenX(next.getX()), getScreenY(next.getY()), connectionThickness);
            }
        }

        for (TileView tile : tiles) tile.display(shapes);

        pieces.removeIf(PieceView::isDespawned);

        for (PieceView piece : pieces) piece.display(shapes);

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
        contextButton.setColor(palette.getPrimaryPlayerColor(player));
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

        for (TileView tile : tiles) {
            if (tile.isOverlapping(screenX, screenY)) {
                for (ViewObserver observer : observers) observer.onTileClick(tile.getModel());
                return true;
            }
        }

        if (contextButton.isOverlapping(screenX, screenY)) {
            for (ViewObserver observer : observers) observer.onButtonClick();
        }
        return false;
    }

    protected float getSpacing() { return View.VIEW_BORDER / (float)(model.getBoard().getHeight() + 1); }

    private void createTileViews() {
        for (Tile tile : model.getBoard().getTiles()) {
            tiles.add(new TileView(this, tile, palette.inferTileColor(tile),
                                    getScreenX(tile.getX()), getScreenY(tile.getY())));
        }
    }

    private void createPieceViews() {
        for (Piece piece : model.getBoard().getPieces()) {
            pieces.add(new PieceView(this, piece, palette.getPrimaryPlayerColor(piece.getOwner())));
        }
    }
}
