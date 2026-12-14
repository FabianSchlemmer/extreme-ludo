package extremeludo.model;

import java.util.Iterator;

public class Board {
    public static final int WIDTH = 11;
    public static final int HEIGHT = 11;

    private static final int p1HomeX = 0;
    private static final int p1HomeY = 0;

    private static final int p2HomeX = 9;
    private static final int p2HomeY = 0;

    private static final int p3HomeX = 9;
    private static final int p3HomeY = 9;

    private static final int p4HomeX = 0;
    private static final int p4HomeY = 9;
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

        createHomeTiles();

        floodConnections(getTile(0, 4), getTile(1, 4));
        floodConnections(getTile(0, 5), getTile(1, 5));
        floodConnections(getTile(5, 0), getTile(5, 1));
        floodConnections(getTile(10, 5), getTile(9, 5));
        floodConnections(getTile(5, 10), getTile(5, 9));
    
        connectHome();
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
        && !current.isHome()    // Home tile purpose
        && !next.isHome()       // Home tile purpose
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

    private void connectHomeToStart(Tile[] homeTiles, Tile start){
        for( Tile home : homeTiles) {
            home.connectNext(start);
            start.connectPrevious(home);
        }
    }

    private void connectHome(){
        Tile p1Start = getTile(0, 4);
        Tile p2Start = getTile(6, 0);
        Tile p3Start = getTile(10, 6);
        Tile p4Start = getTile(4, 10);


        Tile[] p1Home = {
            getTile(p1HomeX, p1HomeY),
            getTile(p1HomeX+1, p1HomeY),
            getTile(p1HomeX, p1HomeY+1),
            getTile(p1HomeX+1, p1HomeY+1)
        };
        Tile[] p2Home = {
            getTile(p2HomeX, p2HomeY),
            getTile(p2HomeX+1, p2HomeY),
            getTile(p2HomeX, p2HomeY+1),
            getTile(p2HomeX+1, p2HomeY+1)
        };
        Tile[] p3Home = {
            getTile(p3HomeX, p3HomeY),
            getTile(p3HomeX+1, p3HomeY),
            getTile(p3HomeX, p3HomeY+1),
            getTile(p3HomeX+1, p3HomeY+1)
        };
        Tile[] p4Home = {
            getTile(p4HomeX,p4HomeY),
            getTile(p4HomeX+1, p4HomeY),
            getTile(p4HomeX,p4HomeY+1),
            getTile(p4HomeX+1, p4HomeY+1)
        };

        connectHomeToStart(p1Home, p1Start);
        connectHomeToStart(p2Home, p2Start);
        connectHomeToStart(p3Home, p3Start);
        connectHomeToStart(p4Home, p4Start);
    }

    private void createHomeArea(Tile.Type type, int startX, int startY){
        for(int y = 0; y < 2; y++){
            for(int x = 0; x < 2; x++){
                board[startX + x][startY +y] = 
                new Tile(this, type, startX+x, startY+y);
            }
        }
    }
     private void createHomeTiles(){

        createHomeArea(Tile.Type.P1_HOME, p1HomeX, p1HomeY);

        createHomeArea(Tile.Type.P2_HOME, p2HomeX, p2HomeY);

        createHomeArea(Tile.Type.P3_HOME, p3HomeX, p3HomeY);

        createHomeArea(Tile.Type.P4_HOME, p4HomeX, p4HomeY);
    }

    public int getP1HomeX() {return p1HomeX;}
    public int getP1HomeY() {return p1HomeY;}

    public int getP2HomeX() {return p2HomeX;}
    public int getP2HomeY() {return p2HomeY;}

    public int getP3HomeX() {return p3HomeX;}
    public int getP3HomeY() {return p3HomeY;}

    public int getP4HomeX() {return p4HomeX;}
    public int getP4HomeY() {return p4HomeY;}



}
