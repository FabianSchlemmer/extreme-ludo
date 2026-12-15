package extremeludo.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Board {
    public static final int WIDTH = 11;
    public static final int HEIGHT = 11;

    private Model parentModel;
    private Tile[][] board;
    private List<Piece> pieces;

    public Board(Model model) {
        parentModel = model;
        board = new Tile[WIDTH][HEIGHT];
        pieces = new ArrayList<>();
    }

    public Iterable<Tile> getTiles() {
        return() -> new Iterator<>() {
            private int nextX = 0;
            private int nextY = 0;

            { advance(); }

            private void advance() {
                while (nextY < HEIGHT) {
                    if (nextX >= WIDTH) {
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
                return nextX < WIDTH && nextY < HEIGHT;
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

    public Tile getTile(int x, int y) {
        if (x < 0 || x >= WIDTH || y < 0 || y >= HEIGHT) return null;

        return board[x][y];
    }

    public List<Piece> getPieces() { return pieces; }

    protected void setTile(int x, int y, Tile tile) { board[x][y] = tile; }

    protected void addPiece(Piece piece) { pieces.add(piece); }

    protected Model getModel() { return parentModel; }
}
