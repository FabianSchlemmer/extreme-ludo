package extremeludo.model;

import java.util.ArrayList;
import java.util.List;

public class Model {
    private Board board;
    private List<ModelObserver> observers;
    private int rolled;
    private Dice dice;

    public Model() {
        board = new Board(this);
        observers = new ArrayList<>();
        dice = new Dice();
    }

    public void update() {}

    public void registerObserver(ModelObserver observer) { observers.add(observer); }

    public Board getBoard() {
        return board;
    }

    public void createPiece(PlayerId player, Tile tile) {
        Piece piece = new Piece(player);
        tile.setOccupant(piece);
        for (ModelObserver observer : observers) observer.onPieceSpawn(piece);
    }

    // TODO: for testing
    public void rollDie() {
        rolled = dice.getDiceRollNumber();
        for (ModelObserver observer : observers) observer.onDieRoll(PlayerId.P1, 4);
    }

    public int getRoll() { return rolled; }

    protected void clearRoll() { rolled = 0; }

    // rolls the dice
    public int rollDice(){
        dice.roll();
        rolled = dice.getDiceRollNumber();
        return rolled;
    }
}
