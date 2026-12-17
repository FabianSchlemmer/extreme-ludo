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

    private OrthographicCamera camera;
    private FitViewport viewport;
    private ShapeRenderer shapes;
    private SpriteBatch sprites;
    private final BitmapFont FONT;

    private final Palette PALETTE;
    private DieView die;
    private BoardView board;
    private List<ViewObserver> observers;

    // Context Button
    private final float BUTTONX = 240;
    private final float BUTTONY = 80;
    private final float BUTTONRADIUS = 60;
    private final String ROLL_TEXT = "Roll";
    private final String MOVING_TEXT = "Moving";
    private final String END_TURN_TEXT = "End Turn";

    protected ContextDependantButton contextButton;

    public View(Model model) {
        model.registerObserver(this);

        camera = new OrthographicCamera();
        viewport = new FitViewport(VIEW_BORDER, VIEW_BORDER, camera);
        shapes = new ShapeRenderer();
        sprites = new SpriteBatch();
        FONT = new BitmapFont();

        PALETTE = new PaletteBuilder().build();
        contextButton = new ContextDependantButton(BUTTONX, BUTTONY, BUTTONRADIUS, ROLL_TEXT);
        contextButton.setColor(PALETTE.getPrimaryPlayerColor(PlayerId.P1));

        die = new DieView();
        observers = new ArrayList<>();

        board = new BoardView(this, model.getBoard(), PALETTE);
        board.createTileViews();
        board.createPieceViews();
    }

    // Convert from Board space to Screen space
    public float getScreenX(int x) {
        return (x + 1) * board.getSpacing();
    }

    // Convert from Board space to Screen space
    public float getScreenY(int y) {
        return VIEW_BORDER - (y + 1) * board.getSpacing();
    }

    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    public void update() {
        ScreenUtils.clear(0.867f, 0.733f, 0.533f, 1);
        viewport.apply();

        shapes.setProjectionMatrix(camera.combined);
        shapes.begin(ShapeRenderer.ShapeType.Filled);

        board.display(shapes);
        contextButton.draw(shapes);
        die.display(shapes);

        shapes.end();

        FONT.setColor(Color.BLACK);
        FONT.getData().setScale(2f);
        sprites.setProjectionMatrix(camera.combined);
        sprites.begin();

        contextButton.drawButtonText(sprites, FONT);
        die.drawResultText(sprites, FONT);

        sprites.end();
    }

    @Override
    public void dispose() {
        shapes.dispose();
        sprites.dispose();
        FONT.dispose();
    }

    public void registerViewObserver(ViewObserver observer) { observers.add(observer); }

    @Override
    public void onDieRoll(PlayerId player, int result) {
        die.diceStartRolling(result);
        contextButton.enable();
        contextButton.setLabel(MOVING_TEXT);
        contextButton.setColor(PALETTE.getSecondaryPlayerColor(player));
    }

    @Override
    public void onTurnStart(PlayerId player) {
        contextButton.setColor(PALETTE.getPrimaryPlayerColor(player));
        contextButton.setLabel(ROLL_TEXT);
    }

    @Override
    public void onTurnEnd(PlayerId player) {
        contextButton.enable();
        contextButton.setColor(PALETTE.getPrimaryPlayerColor(player));
        contextButton.setLabel(END_TURN_TEXT);
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (button != Input.Buttons.LEFT) return false;

        // Convert from Gdx Screen space to 2D world space
        Vector2 tmp = new Vector2();
        viewport.unproject(tmp.set(screenX, screenY));
        screenX = (int)tmp.x;
        screenY = (int)tmp.y;

        Piece piece = board.overlappingPiece(screenX, screenY);
        if (piece != null) {
            for (ViewObserver observer : observers) observer.onPieceClick(piece);
            return true;
        }

        Tile tile = board.overlappingTile(screenX, screenY);
        if (tile != null) {
            for (ViewObserver observer : observers) observer.onTileClick(tile);
            return true;
        }

        if (contextButton.isOverlapping(screenX, screenY)) {
            for (ViewObserver observer : observers) observer.onButtonClick();
        }
        return false;
    }
}
