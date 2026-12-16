package extremeludo.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Tile {
    // Player 1 starts top left, Player 2 top right, Player 3 bottom left, Player 4 bottom right
    public enum Type {
        NORMAL,
        P1_START,
        P1_EXCLUSIVE,
        P1_HOME,
        P2_START,
        P2_EXCLUSIVE,
        P2_HOME,
        P3_START,
        P3_EXCLUSIVE,
        P3_HOME,
        P4_START,
        P4_EXCLUSIVE,
        P4_HOME,
        GOAL
    }

    private Board parentBoard;
    private final Type TYPE;
    private final int X;
    private final int Y;
    private List<Tile> previous;
    private List<Tile> next;
    private Piece occupant;

    public Tile(Board board, Type type, int x, int y) {
        parentBoard = board;
        this.TYPE = type;
        this.X = x;
        this.Y = y;
        previous = new ArrayList<>();
        next = new ArrayList<>();
    }

    public Type getType() {
        return TYPE;
    }

    public int getX() {
        return X;
    }

    public int getY() {
        return Y;
    }

    public Piece getOccupant() { return occupant; }

    public void setOccupant(Piece piece) {
        occupant = piece;
        piece.setX(X);
        piece.setY(Y);
        piece.setParent(this);
    }

    public void clearOccupant() {
        if (occupant != null) {
            occupant.setParent(null);
            occupant = null;
        }
    }

    public List<Tile> getNext() { return Collections.unmodifiableList(next); }

    public List<Tile> getPrevious() { return Collections.unmodifiableList(previous); }

    public void connectNext(Tile tile) { next.add(tile); }

    public void connectPrevious(Tile tile) { previous.add(tile); }

    public boolean hasConnectionTo(Tile tile) { return previous.contains(tile) || next.contains(tile); }

    public boolean isExclusive() {
        return TYPE == Type.P1_EXCLUSIVE || TYPE == Type.P2_EXCLUSIVE ||
               TYPE == Type.P3_EXCLUSIVE || TYPE == Type.P4_EXCLUSIVE;
    }

    public boolean isGoal() {
        return TYPE == Type.GOAL;
    }

    public boolean isExclusiveFor(PlayerId player) {
        return switch (player) {
            case P1 -> TYPE == Type.P1_EXCLUSIVE;
            case P2 -> TYPE == Type.P2_EXCLUSIVE;
            case P3 -> TYPE == Type.P3_EXCLUSIVE;
            case P4 -> TYPE == Type.P4_EXCLUSIVE;
        };
    }

    public boolean isHome() {
         return TYPE == Type.P1_HOME || TYPE == Type.P2_HOME ||
                TYPE == Type.P3_HOME || TYPE == Type.P4_HOME;
    }

    public boolean isHomeFor(PlayerId player) {
         return switch (player) {
            case P1 -> TYPE == Type.P1_HOME;
            case P2 -> TYPE == Type.P2_HOME;
            case P3 -> TYPE == Type.P3_HOME;
            case P4 -> TYPE == Type.P4_HOME;
        };
    }

    protected Board getBoard() { return parentBoard; }
}
