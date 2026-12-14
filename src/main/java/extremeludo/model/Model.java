package extremeludo.model;

import java.util.ArrayList;
import java.util.List;

public class Model {
    private State state;
    private PlayerId currentPlayer;
    private Board board;
    private List<ModelObserver> observers;
    private int rolled;
    private final int[] points = new int[4];
    private PlayerId winner = null; 
    private static final int winningPoints = 4; 
    private Die die;

    public Model() {
        state = State.TURN_START;
        currentPlayer = PlayerId.P1;
        board = new Board(this);
        observers = new ArrayList<>();
        die = new Die();
    }

    public State getState() { return state; }

    public void endTurn() {
        currentPlayer = currentPlayer.next();
        state = State.TURN_START;
        for (ModelObserver observer : observers) observer.onTurnStart(currentPlayer);
    }

    public void update() {}

    public void registerObserver(ModelObserver observer) { observers.add(observer); }

    public Board getBoard() { return board; }

    public void createPiece(PlayerId player, Tile tile) {
        Piece piece = new Piece(player, tile.getX(), tile.getY());
        tile.setOccupant(piece);
        for (ModelObserver observer : observers) observer.onPieceSpawn(piece);
    }

    public void rollDie() {
        if (isGameOver() || state != State.TURN_START) return;
        
        rolled = die.roll();
        for (ModelObserver observer : observers) observer.onDieRoll(currentPlayer, rolled);
        state = State.ROLLED;
    }

    public int getRoll() { return rolled; }

    public int getPoints(PlayerId player) { return points[player.ordinal()]; }

    public boolean isGameOver() { return winner != null; }

    public PlayerId getWinner() { return winner; }

    protected void setState(State state) { this.state = state; }

    protected void clearRoll() { rolled = 0; }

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
}
