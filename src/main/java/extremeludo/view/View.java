package extremeludo.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.ScreenUtils;
import extremeludo.model.Model;
import extremeludo.model.Point;

import java.util.List;

public class View implements Disposable {
    private final Model model;
    private ShapeRenderer shapes;

    public View(Model model) {
        this.model = model;
        shapes = new ShapeRenderer();
    }

    public void update() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        shapes.begin(ShapeRenderer.ShapeType.Filled);
        shapes.setColor(Color.ORANGE);
        Point[] triangle = model.getTriangle();
        shapes.triangle(
                triangle[0].getX(), triangle[0].getY(),
                triangle[1].getX(), triangle[1].getY(),
                triangle[2].getX(), triangle[2].getY());
        shapes.end();
    }

    @Override
    public void dispose() {
        shapes.dispose();
    }
}
