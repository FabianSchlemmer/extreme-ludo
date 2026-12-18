package extremeludo.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import extremeludo.model.Board;
import extremeludo.model.Piece;
import extremeludo.model.Tile;

import java.util.ArrayList;
import java.util.List;

public class BoardView {
    private View view;
    private Board board;
    private Palette palette;

    private List<TileView> tiles;
    private List<PieceView> pieces;

    private final float CONNECTION_THICKNESS = 7;

    public BoardView(View view, Board board, Palette palette) {
        this.view = view;
        this.board = board;
        this.palette = palette;

        tiles = new ArrayList<>();
        pieces = new ArrayList<>();
    }

    public void display(ShapeRenderer shapes) {
        // Draw the connections between Tiles
        for (Tile tile : board.getTiles()) {
            for (Tile next : tile.getNext()) {

                if(tile.isHome() || next.isHome()) continue;

                shapes.setColor(Color.BLACK);
                shapes.rectLine(view.getScreenX(tile.getX()), view.getScreenY(tile.getY()),
                        view.getScreenX(next.getX()), view.getScreenY(next.getY()), CONNECTION_THICKNESS);
            }
        }

        for (TileView tile : tiles) tile.display(shapes);
        for (PieceView piece : pieces) piece.display(shapes);
    }

    public Piece overlappingPiece(float screenX, float screenY) {
        for (PieceView piece : pieces) if (piece.isOverlapping(screenX, screenY)) return piece.getModel();
        return null;
    }

    public Tile overlappingTile(float screenX, float screenY) {
        for (TileView tile : tiles) if (tile.isOverlapping(screenX, screenY)) return tile.getModel();
        return null;
    }

    protected View getView() { return view; }

    protected float getSpacing() { return View.VIEW_BORDER / (float)(board.getHeight() + 1); }

    protected void createTileViews() {
        for (Tile tile : board.getTiles()) {
            tiles.add(new TileView(this, tile, palette.inferTileColor(tile),
                    view.getScreenX(tile.getX()), view.getScreenY(tile.getY())));
        }
    }

    protected void createPieceViews() {
        for (Piece piece : board.getPieces()) {
            pieces.add(new PieceView(this, piece, palette.getPrimaryPlayerColor(piece.getOwner())));
        }
    }

    protected void removePiece(PieceView piece) { pieces.remove(piece); }
}
