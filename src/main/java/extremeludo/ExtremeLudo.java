package extremeludo;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import extremeludo.controller.Controller;
import extremeludo.model.PlayerId;
import extremeludo.model.Model;
import extremeludo.controller.RollController;
import extremeludo.view.View;
import extremeludo.controller.DiceController;

public class ExtremeLudo extends ApplicationAdapter {
    private Model model;
    private RollController rollController;
    private View view;
    private DiceController diceController;
    private Controller controller;

    @Override
    public void create() {
        model = new Model();
        controller = new Controller(model);
        rollController= new RollController();
        view = new View(model);
        Gdx.input.setInputProcessor(view);
        view.registerViewObserver(controller);

        // TODO: for testing
        model.createPiece(PlayerId.P1, model.getBoard().getTile(4, 0));
        model.createPiece(PlayerId.P1, model.getBoard().getTile(10, 4));
        model.createPiece(PlayerId.P2, model.getBoard().getTile(4, 10));
        model.rollDice();
        
        diceController = new DiceController(model, rollController);
        Gdx.input.setInputProcessor(diceController);
    }

    @Override
    public void render() {
        model.update();
        view.update();
        rollController.update();
        diceController.update();
    }

    @Override
    public void dispose() {
        view.dispose();
        rollController.dispose();
    }
}
