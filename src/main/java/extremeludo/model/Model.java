package extremeludo.model;

import java.util.ArrayList;
import java.util.List;

public class Model {
    private State state;
    private PlayerId currentPlayer;
    private Board board;
    private List<ModelObserver> observers;
    private int rolled;
    private final int[] POINTS = new int[4];
    private PlayerId winner = null; 
    private static final int WINNING_POINTS = 4;
    private Die die;

    public Model(int width, int height) {
        state = State.TURN_START;
        currentPlayer = PlayerId.P1;
        board = new Board(this, width, height);
        observers = new ArrayList<>();
        die = new Die();
    }

    public State getState() { return state; }

    public void endTurn() {
        currentPlayer = currentPlayer.next();
        state = State.TURN_START;
        for (ModelObserver observer : observers) observer.onTurnStart(currentPlayer);
    }

    public void registerObserver(ModelObserver observer) { observers.add(observer); }

    public Board getBoard() { return board; }

    public void rollDie() {
        if (isGameOver() || state != State.TURN_START) return;
        
        rolled = die.roll();
        for (ModelObserver observer : observers) observer.onDieRoll(currentPlayer, rolled);
        state = State.ROLLED;

        for (Piece piece : board.getPieces()) {
            if (piece.getOwner() == currentPlayer && piece.canMove()) return;
        }

        consumeMove();
    }

    public int getRoll() { return rolled; }

    public int getPoints(PlayerId player) { return POINTS[player.ordinal()]; }

    public boolean isGameOver() { return winner != null; }

    public PlayerId getWinner() { return winner; }

    protected void consumeMove() {
        state = State.MOVED;
        for (ModelObserver observer : observers) observer.onTurnEnd(currentPlayer);
    }

    protected void clearRoll() { rolled = 0; }

    protected void awardPoint(PlayerId player) {
        if (isGameOver()) return;

        POINTS[player.ordinal()]++;

        if (POINTS[player.ordinal()] >= WINNING_POINTS) {
            winner = player;
            clearRoll();

            // Temp winning text in terminal
            System.out.println(player + " wins the game!");
        }
    }
}
