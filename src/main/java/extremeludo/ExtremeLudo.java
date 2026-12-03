package extremeludo;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;

import extremeludo.model.Model;
import extremeludo.view.RollingView;
import extremeludo.view.View;
import extremeludo.controller.DiceController;

public class ExtremeLudo extends ApplicationAdapter {
    private Model model;
    private RollingView rollingView;
    private View view;
    private DiceController diceController;

    @Override
    public void create() {
        model = new Model();
        rollingView = new RollingView();
        view = new View(model, rollingView);
        diceController = new DiceController(model, rollingView);

        Gdx.input.setInputProcessor(diceController);
    }

    @Override
    public void render() {
        model.update();
        view.update();
        rollingView.update();
        diceController.update();
    }

    @Override
    public void dispose() {
        view.dispose();
        rollingView.dispose();
    }
}
