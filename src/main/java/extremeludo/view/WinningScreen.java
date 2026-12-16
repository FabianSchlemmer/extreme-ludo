package extremeludo.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import extremeludo.model.PlayerId;

public class WinningScreen extends InputAdapter implements Disposable {

    private final PlayerId WINNER;
    private final OrthographicCamera CAMERA;
    private final FitViewport VIEWPORT;
    private final ShapeRenderer SHAPES;
    private final SpriteBatch SPRITES;
    private final BitmapFont FONT;
    private final GlyphLayout LAYOUT;
    private final Runnable RESTART_GAME;
    private final Runnable RETURN_TO_MENU;

    private final Rectangle RESTART_BUTTON = new Rectangle(200, 300, 400, 70);

    private final Rectangle EXIT_BUTTON = new Rectangle(200, 200, 400, 70);

    public WinningScreen(PlayerId winner, Runnable restartGame, Runnable returnToMenu) {
        this.WINNER = winner;
        this.RESTART_GAME = restartGame;
        this.RETURN_TO_MENU = returnToMenu;

        CAMERA = new OrthographicCamera();

        VIEWPORT = new FitViewport(View.VIEW_BORDER, View.VIEW_BORDER, CAMERA);

        SHAPES = new ShapeRenderer();
        SPRITES = new SpriteBatch();
        FONT = new BitmapFont();
        LAYOUT = new GlyphLayout();

        resize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    public void resize(int width, int height) { VIEWPORT.update(width, height, true); }

    public void update() {
        ScreenUtils.clear(0.867f, 0.733f, 0.533f, 1);
        VIEWPORT.apply();

        // Draw buttons
        SHAPES.setProjectionMatrix(CAMERA.combined);
        SHAPES.begin(ShapeRenderer.ShapeType.Filled);

        SHAPES.setColor(Color.FOREST);
        SHAPES.rect(RESTART_BUTTON.x, RESTART_BUTTON.y, RESTART_BUTTON.width, RESTART_BUTTON.height);

        SHAPES.setColor(Color.BROWN);
        SHAPES.rect(EXIT_BUTTON.x, EXIT_BUTTON.y, EXIT_BUTTON.width, EXIT_BUTTON.height);

        SHAPES.end();

        // Draw text
        SPRITES.setProjectionMatrix(CAMERA.combined);
        SPRITES.begin();

        drawCenteredText("Congratulations!", 650, 3f, Color.BLACK);

        drawCenteredText("Player " + (WINNER.ordinal() + 1) + " wins!", 550, 4f, getWinnerColor());

        drawCenteredText("4 points scored", 470, 2f, Color.BLACK);

        drawCenteredText("Play Again", 345, 2f, Color.WHITE);

        drawCenteredText("Main Menu", 245, 2f, Color.WHITE);

        SPRITES.end();
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (button != Input.Buttons.LEFT) return false;

        Vector2 position = new Vector2(screenX, screenY);
        VIEWPORT.unproject(position);

        if (RESTART_BUTTON.contains(position.x, position.y)) {
            Gdx.app.postRunnable(RESTART_GAME);
            return true;
        }

        if (EXIT_BUTTON.contains(position.x, position.y)) {
            Gdx.app.postRunnable(RETURN_TO_MENU);;
            return true;
        }

        return false;
    }

    @Override
    public void dispose() {
        SHAPES.dispose();
        SPRITES.dispose();
        FONT.dispose();
    }

    private void drawCenteredText(String text, float y, float scale, Color color) {
        FONT.getData().setScale(scale);
        FONT.setColor(color);

        LAYOUT.setText(FONT, text);

        float x = (View.VIEW_BORDER - LAYOUT.width) / 2;
        FONT.draw(SPRITES, LAYOUT, x, y);
    }

    private Color getWinnerColor() {
        return switch (WINNER) {
            case P1 -> Color.RED;
            case P2 -> Color.BLUE;
            case P3 -> Color.FOREST;
            case P4 -> Color.GOLD;
        };
    }
}