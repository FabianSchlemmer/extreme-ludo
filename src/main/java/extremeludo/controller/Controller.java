package extremeludo.controller;

import com.badlogic.gdx.Gdx;
import extremeludo.model.*;
import extremeludo.view.InputListener;

public class Controller implements InputListener {
    private final Model model;

    public Controller(Model model) {
        this.model = model;
    }

    public void update() {
        float x = Gdx.input.getX();
        float y = Gdx.graphics.getHeight() - Gdx.input.getY();
    }

    @Override
    public void onPieceClick(Piece piece) {

    }

    @Override
    public void onTileClick(Tile tile) {

    }
}
