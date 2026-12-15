package extremeludo;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;

import extremeludo.controller.Controller;
import extremeludo.model.CreatePieces;
import extremeludo.model.Model;
import extremeludo.model.PlayerId;
import extremeludo.view.MainMenuScreen;
import extremeludo.view.View;
import extremeludo.view.WinningScreen;

public class ExtremeLudo extends ApplicationAdapter {

    private Model model;
    private View view;
    private Controller controller;

    private WinningScreen winningScreen; 
    private MainMenuScreen mainMenuScreen;

    @Override
    public void create() {
        showMainMenu();
    }

    private void showMainMenu() {

    if (winningScreen != null) {
        winningScreen.dispose();
        winningScreen = null;
    }

    if (view != null) {
        view.dispose();
        view = null;
    }

    if (mainMenuScreen == null) {

        mainMenuScreen = new MainMenuScreen(
                this::startNewGame
        );
    }

    Gdx.input.setInputProcessor(mainMenuScreen);
    }

    private void startNewGame() {

        if (mainMenuScreen != null) {
            mainMenuScreen.dispose();
            mainMenuScreen = null;
        }

        // Dispose of previous winning screen
        if (winningScreen != null) {
            winningScreen.dispose();
            winningScreen = null;
        }

        // Dispose of previous game view
        if (view != null) {
            view.dispose();
        }

        // Create a completely fresh game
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

        view.resize(
                Gdx.graphics.getWidth(),
                Gdx.graphics.getHeight()
        );

        // Existing test pieces
        model.createPiece(
                PlayerId.P1,
                model.getBoard().getTile(4, 0)
        );

        model.createPiece(
                PlayerId.P1,
                model.getBoard().getTile(10, 4)
        );

        model.createPiece(
                PlayerId.P2,
                model.getBoard().getTile(4, 10)
        );

        model.createPiece(
        PlayerId.P1,
        model.getBoard().getTile(4, 5)
        );

        model.rollDie();
    }

    private void showWinningScreen() {

        winningScreen = new WinningScreen(
                model.getWinner(),
                this::startNewGame,
                this::showMainMenu
        );

        CreatePieces.createHomePieces(model);

        Gdx.input.setInputProcessor(winningScreen);

    }

    @Override
    public void resize(int width, int height) {

        if (mainMenuScreen != null) {
            mainMenuScreen.resize(width, height);

        } else if (winningScreen != null) {
            winningScreen.resize(width, height);

        } else if (view != null) {
            view.resize(width, height);
        }
    }

    @Override
    public void render() {

        if (mainMenuScreen != null) { 
            
            mainMenuScreen.update(); 

        } else if (model.isGameOver()) {
            
            if (winningScreen == null) {
                showWinningScreen();
            }

            winningScreen.update();

        } else {
            model.update();
            view.update();
        }
    }

    @Override
    public void dispose() {

        if (mainMenuScreen != null) {
            mainMenuScreen.dispose();
        }
       
        if (winningScreen != null) {
            winningScreen.dispose();
        }

        if (view != null) {
            view.dispose();
        }
    }
}