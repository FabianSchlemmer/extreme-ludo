package extremeludo.model;

import java.util.ArrayList;
import java.util.List;

public class Piece {
    private Tile parentTile;
    private PlayerId owner;
    private List<PieceObserver> observers;
    private int x;
    private int y;
    private boolean selected;

    protected Piece(PlayerId owner) {
        this.owner = owner;
        observers = new ArrayList<>();
        selected = false;
    }

    public PlayerId getOwner() { return owner; }

    public void registerObserver(PieceObserver observer) { observers.add(observer); }

    public int getX() { return x; }

    public int getY() { return y; }

    public boolean isSelected() { return selected; }

    public boolean tryMoveTo(Tile tile) {
        Model model = parentTile.getBoard().getModel();
        int rolled = model.getRoll();
        if (rolled <= 0) return false;

        Tile destination = parentTile;
        while (rolled > 0) {
            // TODO: check for a branch into the (correct) goal straight
            destination = destination.getNext().getFirst();
            rolled--;
        }

        // TODO: handle kicking enemy pieces
        if (destination != tile || destination.getOccupant() != null) return false;

        int prevX = x;
        int prevY = y;
        parentTile.clearOccupant();
        destination.setOccupant(this);
        model.clearRoll();

        for (PieceObserver observer : observers) observer.onMove(prevX, prevY);

        return true;
    }

    public void select() {
        if (selected) return;

        selected = true;
        for (PieceObserver observer : observers) observer.onSelect();
    }

    public void deselect() {
        if (!selected) return;

        selected = false;
        for (PieceObserver observer : observers) observer.onDeselect();
    }

    protected void setX(int newX) { x = newX; }

    protected void setY(int newY) { y = newY; }

    protected void setParent (Tile tile) { parentTile = tile; }

    protected Tile getTile() { return parentTile; }
}
