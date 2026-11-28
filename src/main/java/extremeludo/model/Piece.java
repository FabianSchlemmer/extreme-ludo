package extremeludo.model;

import java.util.ArrayList;
import java.util.List;

public class Piece {
    private PlayerId owner;
    private List<PieceObserver> observers;

    protected Piece(PlayerId owner) {
        this.owner = owner;
        observers = new ArrayList<>();
    }

    public PlayerId getOwner() { return owner; }

    public void registerObserver(PieceObserver observer) { observers.add(observer); }
}
