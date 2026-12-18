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
    private final int spawnX;
    private final int spawnY;

    protected Piece(PlayerId owner, Tile spawnTile) {
        this.owner = owner;
        observers = new ArrayList<>();
        selected = false;
        this.spawnX = spawnTile.getX();
        this.spawnY = spawnTile.getY();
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

    public PlayerId getOwner() { return owner; }

    public void registerObserver(PieceObserver observer) { observers.add(observer); }

    public int getX() { return x; }

    public int getY() { return y; }

    public boolean isSelected() { return selected; }

    public boolean canMove() {
        // prevent despawned pieces from moving
        if (parentTile == null) return false;

        Model model = parentTile.getBoard().getModel();
        // prevent movement after game is finished
        if (model.isGameOver() || model.getState() != State.ROLLED) return false;

        int rolled = model.getRoll();
        if (parentTile.isHomeFor(owner) && rolled != 1 && rolled != 6) return false;

        Tile destination = getReachableTile(rolled);
        if (destination == null) return false;
        Piece occupant = destination.getOccupant();
        if (occupant != null && occupant.getOwner() == owner) return false;

        return true;
    }

    public boolean tryMoveTo(Tile tile) {
        if (!canMove()) return false;
        
        Model model = parentTile.getBoard().getModel();
        
        int rolled = model.getRoll();
        Tile destination = getReachableTile(rolled);
        if (destination == null || destination != tile) return false;

        Piece occupant = destination.getOccupant();

        if (occupant != null) { occupant.returnToHome(); }

        // Handles scoring when goal tile reached
        if (destination.isGoal()) {
            despawn();
            model.awardPoint(owner);
            model.consumeMove();
            return true;
        }

        int prevX = x;
        int prevY = y;
        parentTile.clearOccupant();
        destination.setOccupant(this);

        model.consumeMove();

        for (PieceObserver observer : observers) observer.onMove(prevX, prevY);

        return true;
    }

    protected void setX(int newX) { x = newX; }

    protected void setY(int newY) { y = newY; }

    protected void setParent (Tile tile) { parentTile = tile; }

    protected Tile getTile() { return parentTile; }

    private Tile getReachableTile(int steps) {
        Tile destination = parentTile;
        while (steps > 0) {
            destination = getNextTile(destination);
            if (destination == null) return null;
            steps--;

            // Stop movement when goal has been reached
            if (destination.isGoal()) break;
        }

        return destination;
    }

    private Tile getNextTile(Tile current) {
        Tile normalNext = null;
        for (Tile next : current.getNext()) {
            if (next.isExclusiveFor(owner)) {
                return next;
            }
            if (!next.isExclusive()) {
                normalNext = next;
            }
        }
        return normalNext;
    }

    private void returnToHome() {
        int prevX = x;
        int prevY = y;

        Board board = parentTile.getBoard();

        Tile homeTile = board.getTile(spawnX, spawnY);

        parentTile.clearOccupant();

        homeTile.setOccupant(this);

        for (PieceObserver observer : observers) {
            observer.onMove(prevX, prevY);
        }
    }

    // helper method for despawning
    private void despawn() {
        deselect();

        Board board = parentTile.getBoard();

        parentTile.clearOccupant();
        board.removePiece(this);

        for (PieceObserver observer : observers) {
            observer.onDespawn();
        }
    }
}
