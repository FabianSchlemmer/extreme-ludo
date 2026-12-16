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

public class MainMenuScreen extends InputAdapter implements Disposable {
    private final OrthographicCamera CAMERA;
    private final FitViewport VIEWPORT;

    private final Texture BACKGROUND;
    private final SpriteBatch SPRITES;
    private final ShapeRenderer SHAPES;
    private final BitmapFont FONT;
    private final GlyphLayout LAYOUT;

    private final Runnable START_GAME;

    private final Color ORANGE = Color.valueOf("FF9900");
    private final Color BLUE = Color.valueOf("1D5273");

    private final Rectangle PLAY_BUTTON = new Rectangle(180, 220, 440, 100);

    private final Rectangle EXIT_BUTTON = new Rectangle(180, 85, 440, 100);

    public MainMenuScreen(Runnable startGame) {
        this.START_GAME = startGame;

        CAMERA = new OrthographicCamera();
        VIEWPORT = new FitViewport(800, 800, CAMERA);

        BACKGROUND = new Texture(Gdx.files.internal("assets/Ludo_main_menu.png"));

        SPRITES = new SpriteBatch();
        SHAPES = new ShapeRenderer();
        FONT = new BitmapFont();
        LAYOUT = new GlyphLayout();

        resize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    public void resize(int width, int height) { VIEWPORT.update(width, height, true); }

    public void update() {
        ScreenUtils.clear(BLUE);
        VIEWPORT.apply();

        // Draw background image
        SPRITES.setProjectionMatrix(CAMERA.combined);
        SPRITES.begin();

        SPRITES.draw(BACKGROUND, 0, 0, 800, 800);

        SPRITES.end();

        // Draw buttons
        SHAPES.setProjectionMatrix(CAMERA.combined);
        SHAPES.begin(ShapeRenderer.ShapeType.Filled);

        drawButton(PLAY_BUTTON);
        drawButton(EXIT_BUTTON);

        SHAPES.end();

        // Draw button text
        SPRITES.begin();

        drawButtonText("PLAY", PLAY_BUTTON);
        drawButtonText("EXIT", EXIT_BUTTON);

        SPRITES.end();
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (button != Input.Buttons.LEFT) return false;

        Vector2 position = new Vector2(screenX, screenY);
        VIEWPORT.unproject(position);

        if (PLAY_BUTTON.contains(position.x, position.y)) {
            Gdx.app.postRunnable(START_GAME);
            return true;
        }

        if (EXIT_BUTTON.contains(position.x, position.y)) {
            Gdx.app.exit();
            return true;
        }

        return false;
    }

    @Override
    public void dispose() {
        BACKGROUND.dispose();
        SPRITES.dispose();
        SHAPES.dispose();
        FONT.dispose();
    }

    private void drawButton(Rectangle button) {
        // Button shadow
        SHAPES.setColor(Color.valueOf("10334A"));
        SHAPES.rect(button.x, button.y - 7, button.width, button.height);

        // Button background
        SHAPES.setColor(ORANGE);
        SHAPES.rect(button.x, button.y, button.width, button.height);
    }

    private void drawButtonText(String text, Rectangle button) {
        FONT.setColor(BLUE);
        FONT.getData().setScale(3.5f);
        LAYOUT.setText(FONT, text);

        float x = button.x + (button.width - LAYOUT.width) / 2;
        float y = button.y + (button.height + LAYOUT.height) / 2;
        FONT.draw(SPRITES, LAYOUT, x, y);
    }
}
