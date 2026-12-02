package extremeludo.model;

import java.util.ArrayList;
import java.util.List;

public class Model {
    private Board board;
    private List<ModelObserver> observers;
    private int rolled;
    private final int[] points = new int[4];
    private PlayerId winner = null; 
    private static final int winningPoints = 4; 

    public Model() {
        board = new Board(this);
        observers = new ArrayList<>();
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
        rolled = 4;
        for (ModelObserver observer : observers) observer.onDieRoll(PlayerId.P1, 4);
    }

    public int getRoll() { return rolled; }

    protected void clearRoll() { rolled = 0; }

    public int getPoints(PlayerId player) { return points[player.ordinal()]; }

    protected void awardPoint(PlayerId player) {

        if (isGameOver()) return; 

        points[player.ordinal()]++;

        if (points[player.ordinal()] >= winningPoints) {
            winner = player; 
            clearRoll(); 

            // Temp winning text in terminal 
            System.out.println(player + " wins the game!");
        }

    }

    public boolean isGameOver() { return winner != null; }

    public PlayerId getWinner() { return winner; } 

}
