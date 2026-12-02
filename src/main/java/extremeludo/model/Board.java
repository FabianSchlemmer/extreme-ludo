package extremeludo.model;

import java.util.Iterator;

public class Board {
    public static final int WIDTH = 11;
    public static final int HEIGHT = 11;
    private Model parentModel;
    private Tile[][] board = new Tile[WIDTH][HEIGHT];

    public Board(Model model) {
        parentModel = model;
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                if ((y < 4 || y > 6) && (x < 4 || x > 6)) continue;
                
                // Removed below line to allow GOAL tile to be created. 
                // if (x == 5 && y == 5) continue;
                
                board[x][y] = new Tile(this, inferTileType(x, y), x, y);
            }
        }
        floodConnections(getTile(0, 4), getTile(1, 4));
        floodConnections(getTile(0, 5), getTile(1, 5));
        floodConnections(getTile(5, 0), getTile(5, 1));
        floodConnections(getTile(10, 5), getTile(9, 5));
        floodConnections(getTile(5, 10), getTile(5, 9));
    
        connectGoal();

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

    protected Model getModel() { return parentModel; }

    private Tile.Type inferTileType(int x, int y) {
        
        if (x == 5 && y == 5) {
            return Tile.Type.GOAL;
        }
        
        if (x == 5) {
            if (y > 0 && y < 5) return Tile.Type.P2_EXCLUSIVE;
            else if (y > 5 && y < 10) return Tile.Type.P4_EXCLUSIVE;

        } else if (y == 5) {
            if (x > 0 && x < 5) return Tile.Type.P1_EXCLUSIVE;
            else if (x > 5 && x < 10) return Tile.Type.P3_EXCLUSIVE;

        } else if (x == 0 && y == 4) return Tile.Type.P1_START;
        else if (x == 6 && y == 0) return Tile.Type.P2_START;
        else if (x == 10 && y == 6) return Tile.Type.P3_START;
        else if (x == 4 && y == 10) return Tile.Type.P4_START;

        return Tile.Type.NORMAL;
    }

    // "Floods" the board with connections between neighbouring tiles of equal exclusivity originating from
    // a starting pair of Tiles. The starting pair does not need to have equal exclusivity.
    private void floodConnections(Tile previous, Tile current) {
        previous.connectNext(current);
        current.connectPrevious(previous);
        
        // Left
        if (shouldConnect(current, getTile(current.getX() - 1, current.getY()))) 
            floodConnections(current, getTile(current.getX() - 1, current.getY()));  
        
        // Up
        else if (shouldConnect(current, getTile(current.getX(), current.getY() - 1))) 
            floodConnections(current, getTile(current.getX(), current.getY() - 1)); 
        
        // Right
        else if (shouldConnect(current, getTile(current.getX() + 1, current.getY()))) 
            floodConnections(current, getTile(current.getX() + 1, current.getY()));
        
        // Down
        else if (shouldConnect(current, getTile(current.getX(), current.getY() + 1)))
            floodConnections(current, getTile(current.getX(), current.getY() + 1));
    }

    private boolean shouldConnect(Tile current, Tile next) {
        return next != null 
        && !current.isGoal()    // Goal purpose
        && !next.isGoal()       // Goal purpose
        && !current.hasConnectionTo(next) 
        && current.isExclusive() == next.isExclusive();
    }

    private void connectGoal() {

        Tile goal = getTile(5, 5);
        
        Tile[] goalEnds = {
            getTile(4, 5),
            getTile(5, 4),
            getTile(6, 5),
            getTile(5, 6),
        };

        for (Tile end : goalEnds) {
            end.connectNext(goal);
            goal.connectPrevious(end);
        }
    }


}
