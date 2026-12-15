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

    private final PlayerId winner;
    private final OrthographicCamera camera;
    private final FitViewport viewport;
    private final ShapeRenderer shapes;
    private final SpriteBatch sprites;
    private final BitmapFont font;
    private final GlyphLayout layout;
    private final Runnable restartGame;
    private final Runnable returnToMenu;

    private final Rectangle restartButton = new Rectangle(200, 300, 400, 70);

    private final Rectangle exitButton = new Rectangle(200, 200, 400, 70);

    public WinningScreen(PlayerId winner, Runnable restartGame, Runnable returnToMenu) {

        this.winner = winner;
        this.restartGame = restartGame;
        this.returnToMenu = returnToMenu;

        camera = new OrthographicCamera();

        viewport = new FitViewport(
                View.VIEW_BORDER,
                View.VIEW_BORDER,
                camera
        );

        shapes = new ShapeRenderer();
        sprites = new SpriteBatch();
        font = new BitmapFont();
        layout = new GlyphLayout();

        resize(Gdx.graphics.getWidth(),
               Gdx.graphics.getHeight());
    }

    public void resize(int width, int height) { viewport.update(width, height, true); }

    public void update() {

        ScreenUtils.clear(0.867f, 0.733f, 0.533f, 1);
        viewport.apply();

        // Draw buttons
        shapes.setProjectionMatrix(camera.combined);
        shapes.begin(ShapeRenderer.ShapeType.Filled);

        shapes.setColor(Color.FOREST);
        shapes.rect(
                restartButton.x,
                restartButton.y,
                restartButton.width,
                restartButton.height
        );

        shapes.setColor(Color.BROWN);
        shapes.rect(
                exitButton.x,
                exitButton.y,
                exitButton.width,
                exitButton.height
        );

        shapes.end();

        // Draw text
        sprites.setProjectionMatrix(camera.combined);
        sprites.begin();

        drawCenteredText(
                "Congratulations!",
                650, 3f, Color.BLACK
        );

        drawCenteredText(
                "Player " + (winner.ordinal() + 1) + " wins!",
                550, 4f, getWinnerColor()
        );

        drawCenteredText(
                "4 points scored",
                470, 2f, Color.BLACK
        );

        drawCenteredText(
                "Play Again",
                345, 2f, Color.WHITE
        );

        drawCenteredText(
                "Main Menu",
                245, 2f, Color.WHITE
        );

        sprites.end();
    }

    private void drawCenteredText(
            String text, float y, float scale, Color color) {

        font.getData().setScale(scale);
        font.setColor(color);

        layout.setText(font, text);

        float x = (View.VIEW_BORDER - layout.width) / 2;

        font.draw(sprites, layout, x, y);
    }

    private Color getWinnerColor() {

        return switch (winner) {
            case P1 -> Color.RED;
            case P2 -> Color.BLUE;
            case P3 -> Color.FOREST;
            case P4 -> Color.GOLD;
        };
    }

    @Override
    public boolean touchDown(
            int screenX, int screenY, int pointer, int button) {

        if (button != Input.Buttons.LEFT) return false;

        Vector2 position = new Vector2(screenX, screenY);

        viewport.unproject(position);

        if (restartButton.contains(position.x, position.y)) {

            Gdx.app.postRunnable(restartGame);
            return true;
        }

        if (exitButton.contains(position.x, position.y)) {

            Gdx.app.postRunnable(returnToMenu);;
            return true;
        }

        return false;
    }

    @Override
    public void dispose() {

        shapes.dispose();
        sprites.dispose();
        font.dispose();
    }
}