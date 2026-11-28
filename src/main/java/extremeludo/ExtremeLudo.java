package extremeludo;

import com.badlogic.gdx.ApplicationAdapter;
import extremeludo.controller.Controller;
import extremeludo.model.Model;
import extremeludo.model.PlayerId;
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
        // TODO: for testing
        model.createPiece(PlayerId.P1, model.getBoard().getTile(4, 0));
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
