package extremeludo.controller;

import com.badlogic.gdx.Gdx;

import extremeludo.model.Model;
import extremeludo.model.ModelObserver;
import extremeludo.model.Piece;
import extremeludo.model.PlayerId;
import extremeludo.model.Tile;
import extremeludo.view.ViewObserver;


public class Controller implements ModelObserver, ViewObserver {


    private final Model model;
    private Piece selectedPiece;
    private PlayerId currentPlayer;
    private int rolled;

    public Controller(Model model) {
        this.model = model;
        model.registerObserver(this);
    }

    public void update() {
        float x = Gdx.input.getX();
        float y = Gdx.graphics.getHeight() - Gdx.input.getY();
    }

    @Override
    public void onPieceSpawn(Piece piece) {}

    @Override
    public void onDieRoll(PlayerId player, int result) {
        currentPlayer = player;
        rolled = result;
    }

    @Override
    public void onPieceClick(Piece piece) {
        
        if (model.isGameOver()) return;

        if (rolled == 0 || piece.getOwner() != currentPlayer) return;

        if (selectedPiece != null) selectedPiece.deselect();

        if (selectedPiece == piece) selectedPiece = null;
        else {
            piece.select();
            selectedPiece = piece;
        }
    }

    @Override
    public void onTileClick(Tile tile) {
        
        if (model.isGameOver()) return;
        
        if (rolled == 0 || selectedPiece == null) return;

        if (selectedPiece.tryMoveTo(tile)) {
            rolled = 0;
            selectedPiece.deselect();
            selectedPiece = null;
        }
    }

    @Override
    public void onRollButtonClick() {
        
        if (model.isGameOver()) return;
        
        if (rolled != 0) return;
        model.rollDie();
    }
}
