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
    private final Type type;
    private final int x;
    private final int y;
    private List<Tile> previous;
    private List<Tile> next;
    private Piece occupant;

    public Tile(Board board, Type type, int x, int y) {
        parentBoard = board;
        this.type = type;
        this.x = x;
        this.y = y;
        previous = new ArrayList<>();
        next = new ArrayList<>();
    }

    public Type getType() {
        return type;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Piece getOccupant() { return occupant; }

    public void setOccupant(Piece piece) {
        occupant = piece;
        piece.setX(x);
        piece.setY(y);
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
        return type == Type.P1_EXCLUSIVE || type == Type.P2_EXCLUSIVE ||
               type == Type.P3_EXCLUSIVE || type == Type.P4_EXCLUSIVE;
    }

    public boolean isGoal() {
        return type == Type.GOAL;
    }

    public boolean isExclusiveFor(PlayerId player) {
        return switch (player) {
            case P1 -> type == Type.P1_EXCLUSIVE;
            case P2 -> type == Type.P2_EXCLUSIVE;
            case P3 -> type == Type.P3_EXCLUSIVE;
            case P4 -> type == Type.P4_EXCLUSIVE;
        };
    }

    public boolean isStart(){
        return type == Type.P1_START || type == Type.P2_START ||
               type == Type.P3_START || type == Type.P4_START;
    };

    public boolean isStartFor(PlayerId player) {
        return switch (player) {
            case P1 -> type == Type.P1_START;
            case P2 -> type == Type.P2_START;
            case P3 -> type == Type.P3_START;
            case P4 -> type == Type.P4_START;
        };
    }

    public boolean isHome(){
         return type == Type.P1_HOME || type == Type.P2_HOME ||
               type == Type.P3_HOME || type == Type.P4_HOME;
        };

    public boolean isHomeFor(PlayerId player) {
         return switch (player) {
            case P1 -> type == Type.P1_HOME;
            case P2 -> type == Type.P2_HOME;
            case P3 -> type == Type.P3_HOME;
            case P4 -> type == Type.P4_HOME;
        };
    }

    protected Board getBoard() { return parentBoard; }
}
