package extremeludo.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class MainMenuScreen extends InputAdapter
        implements Disposable {

    private final OrthographicCamera camera;
    private final FitViewport viewport;

    private final Texture background;
    private final SpriteBatch sprites;
    private final ShapeRenderer shapes;
    private final BitmapFont font;
    private final GlyphLayout layout;

    private final Runnable startGame;

    private final Color orange = Color.valueOf("FF9900");
    private final Color blue = Color.valueOf("1D5273");

    private final Rectangle playButton =
            new Rectangle(180, 220, 440, 100);

    private final Rectangle exitButton =
            new Rectangle(180, 85, 440, 100);

    public MainMenuScreen(Runnable startGame) {

        this.startGame = startGame;

        camera = new OrthographicCamera();
        viewport = new FitViewport(800, 800, camera);

        background = new Texture(
                Gdx.files.internal("assets/Ludo_main_menu.png")
        );

        sprites = new SpriteBatch();
        shapes = new ShapeRenderer();
        font = new BitmapFont();
        layout = new GlyphLayout();

        resize(
                Gdx.graphics.getWidth(),
                Gdx.graphics.getHeight()
        );
    }

    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    public void update() {

        ScreenUtils.clear(blue);
        viewport.apply();

        // Draw background image
        sprites.setProjectionMatrix(camera.combined);
        sprites.begin();

        sprites.draw(background, 0, 0, 800, 800);

        sprites.end();

        // Draw buttons
        shapes.setProjectionMatrix(camera.combined);
        shapes.begin(ShapeRenderer.ShapeType.Filled);

        drawButton(playButton);
        drawButton(exitButton);

        shapes.end();

        // Draw button text
        sprites.begin();

        drawButtonText("PLAY", playButton);
        drawButtonText("EXIT", exitButton);

        sprites.end();
    }

    private void drawButton(Rectangle button) {

        // Button shadow
        shapes.setColor(Color.valueOf("10334A"));

        shapes.rect(
                button.x,
                button.y - 7,
                button.width,
                button.height
        );

        // Button background
        shapes.setColor(orange);

        shapes.rect(
                button.x,
                button.y,
                button.width,
                button.height
        );
    }

    private void drawButtonText(
            String text, Rectangle button) {

        font.setColor(blue);
        font.getData().setScale(3.5f);

        layout.setText(font, text);

        float x = button.x
                + (button.width - layout.width) / 2;

        float y = button.y
                + (button.height + layout.height) / 2;

        font.draw(sprites, layout, x, y);
    }

    @Override
    public boolean touchDown(
            int screenX, int screenY,
            int pointer, int button) {

        if (button != Input.Buttons.LEFT) {
            return false;
        }

        Vector2 position = new Vector2(screenX, screenY);

        viewport.unproject(position);

        if (playButton.contains(position.x, position.y)) {

            Gdx.app.postRunnable(startGame);
            return true;
        }

        if (exitButton.contains(position.x, position.y)) {

            Gdx.app.exit();
            return true;
        }

        return false;
    }

    @Override
    public void dispose() {

        background.dispose();
        sprites.dispose();
        shapes.dispose();
        font.dispose();
    }
}