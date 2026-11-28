package extremeludo.model;

import java.util.ArrayList;
import java.util.List;

public class Piece {
    private PlayerId owner;
    private List<PieceObserver> observers;
    private int x;
    private int y;

    protected Piece(PlayerId owner) {
        this.owner = owner;
        observers = new ArrayList<>();
    }

    public PlayerId getOwner() { return owner; }

    public void registerObserver(PieceObserver observer) { observers.add(observer); }

    public int getX() { return x; }

    public int getY() { return y; }

    protected void setX(int newX) { x = newX; }

    protected void setY(int newY) { y = newY; }
}
