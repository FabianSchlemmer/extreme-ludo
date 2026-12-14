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

    protected Piece(PlayerId owner, int x, int y) {
        this.owner = owner;
        observers = new ArrayList<>();
        selected = false;
        this.x = x;
        this.y = y;
        this.spawnX = x;
        this.spawnY = y;
    }

    public PlayerId getOwner() { return owner; }

    public void registerObserver(PieceObserver observer) { observers.add(observer); }

    public int getX() { return x; }

    public int getY() { return y; }

    public boolean isSelected() { return selected; }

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


    public boolean tryMoveTo(Tile tile) {
        // prevent despawned pieces from moving
        if (parentTile == null) return false;
        
        Model model = parentTile.getBoard().getModel();
        
        if (model.isGameOver() || model.getState() != State.ROLLED) return false; // prevent movement after game is finished
        
        int rolled = model.getRoll();

        if(getTile() != null && 
            getTile().isHomeFor(owner) && rolled != 1 && rolled != 6) {
                System.out.println("You cant move from home");

                return false;
            }

        Tile destination = parentTile;
        while (rolled > 0) {

            destination = getNextTile(destination);
            if (destination == null) return false;
            rolled--;

            // Stop movement when goal has been reached 
            if (destination.isGoal()) { break; } 
        
        }

        if (destination != tile) return false;

        Piece occupant = destination.getOccupant();

        if (occupant != null && occupant.getOwner() == owner) return false;

        if (occupant != null) {
            occupant.returnToHome();
        }

        // Handles scoring when goal tile reached
        if (destination.isGoal()) {

            despawn();
            model.awardPoint(owner);
            
            // Temp testing
            System.out.println(
                owner + " points: " + model.getPoints(owner)
            );

            model.setState(State.MOVED);
            return true;
        }

        int prevX = x;
        int prevY = y;
        parentTile.clearOccupant();
        destination.setOccupant(this);

        model.setState(State.MOVED);

        for (PieceObserver observer : observers) observer.onMove(prevX, prevY);

        return true;
    }

    // helper method for despawning
    private void despawn() {
        deselect();
        parentTile.clearOccupant();

        for (PieceObserver observer : observers) {
            observer.onDespawn();
        }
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
