package game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;

public class App extends ApplicationAdapter {
    private ShapeRenderer shapes;

    @Override
    public void create() {
        shapes = new ShapeRenderer();
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        float x = Gdx.input.getX();
        float y = Gdx.graphics.getHeight() - Gdx.input.getY();

        shapes.begin(ShapeRenderer.ShapeType.Filled);
        shapes.setColor(Color.ORANGE);
        shapes.triangle(x-15, y-15, x+15, y-15, x, y+15);
        shapes.end();
    }

    @Override
    public void dispose() {
        shapes.dispose();
    }
}
