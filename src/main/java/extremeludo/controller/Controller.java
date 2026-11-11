package extremeludo.controller;

import com.badlogic.gdx.Gdx;
import extremeludo.model.Model;
import extremeludo.model.Point;

public class Controller {
    private final Model model;

    public Controller(Model model) {
        this.model = model;
    }

    public void update() {
        float x = Gdx.input.getX();
        float y = Gdx.graphics.getHeight() - Gdx.input.getY();
        model.moveTriangle(new Point(x, y));
    }
}
