package extremeludo.controller;

import extremeludo.model.*;
import extremeludo.view.ViewObserver;


public class Controller implements ModelObserver, ViewObserver {
    private final Model model;
    private Piece selectedPiece;
    private PlayerId currentPlayer;

    public Controller(Model model) {
        this.model = model;
        model.registerObserver(this);
    }

    @Override
    public void onDieRoll(PlayerId player, int result) {
        currentPlayer = player;
    }

    @Override
    public void onTurnStart(PlayerId player) {}

    @Override
    public void onTurnEnd(PlayerId player) {}

    @Override
    public void onPieceClick(Piece piece) {
        if (model.isGameOver()) return;

        // only current player can select pieces, and only if the die has been rolled and the movement not consumed yet
        if (model.getState() != State.ROLLED || piece.getOwner() != currentPlayer) return;

        // deselect currently selected piece if another one is selected
        if (selectedPiece != null) selectedPiece.deselect();

        // deselect current piece if it is selected twice
        if (selectedPiece == piece) selectedPiece = null;
        else {
            piece.select();
            selectedPiece = piece;
        }
    }

    @Override
    public void onTileClick(Tile tile) {
        if (model.isGameOver()) return;

        // cant click on tiles unless it's time to move a piece
        if (model.getState() != State.ROLLED || selectedPiece == null) return;

        if (selectedPiece.tryMoveTo(tile)) {
            selectedPiece.deselect();
            selectedPiece = null;
        }
    }

    @Override
    public void onButtonClick() {
        if (model.isGameOver()) return;

        State state = model.getState();
        if (state == State.TURN_START) model.rollDie();
        else if (state == State.MOVED) model.endTurn();
    }
}
