package extremeludo;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;

import extremeludo.controller.Controller;
import extremeludo.model.Model;
import extremeludo.model.PlayerId;
import extremeludo.model.Tile;
import extremeludo.view.View;
import extremeludo.model.CreatePieces;

public class ExtremeLudo extends ApplicationAdapter {
    private Model model;
    private View view;
    private Controller controller;

    @Override
    public void create() {
        model = new Model();
        controller = new Controller(model);
        view = new View(model);
        Gdx.input.setInputProcessor(view);
        view.registerViewObserver(controller);

        // TODO: for testing
        //model.createPiece(PlayerId.P1, model.getBoard().getTile(4, 0));
        //model.createPiece(PlayerId.P1, model.getBoard().getTile(10, 4));
        //model.createPiece(PlayerId.P2, model.getBoard().getTile(4, 10));
        //model.createPiece(PlayerId.P1, model.getBoard().getTile(0,0));
        
        // Testing piece to reach goal tile
        //model.createPiece(PlayerId.P1, model.getBoard().getTile(4, 5));
        
        model.rollDie();

        // TESTING for final Goal tile implementation below
        System.out.println(
            model.getBoard().getTile(5, 5).getType()
        ); // -> Goal
        System.out.println(
            model.getBoard().getTile(5, 5).isGoal()
        ); // -> True

        Tile goal = model.getBoard().getTile(5, 5);

        System.out.println(
            "Previous tiles: " + goal.getPrevious().size()
            ); // -> Previous tiles: 4
        System.out.println(
            "Next tiles: " + goal.getNext().size()
            ); // -> Next tiles: 0 

        for (Tile previous : goal.getPrevious()) {
            System.out.println(
                previous.getX() + ", " + previous.getY() 
                ); // -> (4,5), (5,4), (6,5), (5,6) correct passage to goal
        }

        CreatePieces.createHomePieces(model);

    }

    @Override
    public void resize(int width, int height) {
        view.resize(width, height);
    }

    @Override
    public void render() {
        model.update();
        view.update();
    }

    @Override
    public void dispose() {
        view.dispose();
    }
}
