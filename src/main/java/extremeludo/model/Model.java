package extremeludo.model;

import java.util.ArrayList;
import java.util.List;

public class Model {
    private Board board;
    private List<ModelObserver> observers;

    public Model() {
        board = new Board();
        observers = new ArrayList<>();
    }

    public void update() {

    }

    public void registerObserver(ModelObserver observer) { observers.add(observer); }

    public Board getBoard() {
        return board;
    }

    public void createPiece(PlayerId player, Tile tile) {
        Piece piece = new Piece(player);
        tile.setOccupant(piece);
        for (ModelObserver observer : observers) { observer.onPieceSpawn(piece); }
    }
}
