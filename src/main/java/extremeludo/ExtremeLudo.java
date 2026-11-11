package extremeludo;

import com.badlogic.gdx.ApplicationAdapter;
import extremeludo.controller.Controller;
import extremeludo.model.Model;
import extremeludo.view.View;

public class ExtremeLudo extends ApplicationAdapter {
    private Model model;
    private View view;
    private Controller controller;

    @Override
    public void create() {
        model = new Model();
        view = new View(model);
        controller = new Controller(model);
    }

    @Override
    public void render() {
        model.update();
        view.update();
        controller.update();
    }

    @Override
    public void dispose() {
        view.dispose();
    }
}
