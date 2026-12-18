package extremeludo.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Board {
    private Model parentModel;
    private Tile[][] board;
    private List<Piece> pieces;

    public Board(Model model, int width, int height) {
        parentModel = model;
        board = new Tile[width][height];
        pieces = new ArrayList<>();
    }

    public Iterable<Tile> getTiles() {
        return() -> new Iterator<>() {
            private int nextX = 0;
            private int nextY = 0;

            { advance(); }

            private void advance() {
                while (nextY < getHeight()) {
                    if (nextX >= getWidth()) {
                        nextX = 0;
                        nextY++;
                    } else {
                        if (board[nextX][nextY] != null) break;
                        nextX++;
                    }
                }
            }

            @Override
            public boolean hasNext() {
                return nextX < getWidth() && nextY < getHeight();
            }

            @Override
            public Tile next() {
                Tile next = board[nextX][nextY];
                nextX++;
                advance();
                return next;
            }
        };
    }

    public int getWidth() {
        return board.length;
    }

    public int getHeight() {
        return board[0].length;
    }

    public Tile getTile(int x, int y) {
        if (x < 0 || x >= getWidth() || y < 0 || y >= getHeight()) return null;

        return board[x][y];
    }

    public List<Piece> getPieces() { return pieces; }

    protected void setTile(int x, int y, Tile tile) { board[x][y] = tile; }

    protected void addPiece(Piece piece) { pieces.add(piece); }

    protected Model getModel() { return parentModel; }

    protected void removePiece(Piece piece) { pieces.remove(piece); } 
}
