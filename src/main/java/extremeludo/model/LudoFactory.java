package extremeludo.model;

public final class LudoFactory {
    private LudoFactory() {}

    /// Creates the model following the basic Ludo ruleset.
    public static Model createDefault() {
        Model model = new Model(11, 11);
        setupDefaultTiles(model.getBoard());
        setupDefaultPieces(model.getBoard());
        return model;
    }

    private static void setupDefaultTiles(Board board) {
        for (int y = 0; y < board.getHeight(); y++) {
            for (int x = 0; x < board.getWidth(); x++) {
                if ((y < 4 || y > 6) && (x < 4 || x > 6)) continue;

                board.setTile(x, y, new Tile(board, inferDefaultTileType(x, y), x, y));
            }
        }

        floodConnections(board, board.getTile(0, 4), board.getTile(1, 4));
        floodConnections(board, board.getTile(0, 5), board.getTile(1, 5));
        floodConnections(board, board.getTile(5, 0), board.getTile(5, 1));
        floodConnections(board, board.getTile(10, 5), board.getTile(9, 5));
        floodConnections(board, board.getTile(5, 10), board.getTile(5, 9));

        setupDefaultHomeTiles(board);
        connectDefaultGoal(board);
    }

    private static void setupDefaultHomeTiles(Board board) {
        setupDefaultHomeTilesHelper(board, Tile.Type.P1_HOME, 0, 0, board.getTile(0, 4));
        setupDefaultHomeTilesHelper(board, Tile.Type.P2_HOME, 9, 0, board.getTile(6, 0));
        setupDefaultHomeTilesHelper(board, Tile.Type.P3_HOME, 9, 9, board.getTile(10, 6));
        setupDefaultHomeTilesHelper(board, Tile.Type.P4_HOME, 0, 9, board.getTile(4, 10));
    }

    private static void setupDefaultHomeTilesHelper(Board board, Tile.Type type, int startX, int startY, Tile spawn) {
        for (int y = startY; y < startY + 2; y++) {
            for (int x = startX; x < startX + 2; x++) {
                Tile tile = new Tile(board, type, x, y);
                tile.connectNext(spawn);
                board.setTile(x, y, tile);
            }
        }
    }

    private static void setupDefaultPieces(Board board) {
        createDefaultPlayerPieces(board, PlayerId.P1, 0, 0);
        createDefaultPlayerPieces(board, PlayerId.P2, 9, 0);
        createDefaultPlayerPieces(board, PlayerId.P3, 9, 9);
        createDefaultPlayerPieces(board, PlayerId.P4, 0, 9);
    }

    private static Tile.Type inferDefaultTileType(int x, int y) {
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
    private static void floodConnections(Board board, Tile previous, Tile current) {
        previous.connectNext(current);
        current.connectPrevious(previous);

        // Left
        if (shouldConnect(current, board.getTile(current.getX() - 1, current.getY())))
            floodConnections(board, current, board.getTile(current.getX() - 1, current.getY()));

            // Up
        else if (shouldConnect(current, board.getTile(current.getX(), current.getY() - 1)))
            floodConnections(board, current, board.getTile(current.getX(), current.getY() - 1));

            // Right
        else if (shouldConnect(current, board.getTile(current.getX() + 1, current.getY())))
            floodConnections(board, current, board.getTile(current.getX() + 1, current.getY()));

            // Down
        else if (shouldConnect(current, board.getTile(current.getX(), current.getY() + 1)))
            floodConnections(board, current, board.getTile(current.getX(), current.getY() + 1));
    }

    private static boolean shouldConnect(Tile current, Tile next) {
        return next != null
                && !current.isGoal()    // Goal purpose
                && !next.isGoal()       // Goal purpose
                && !current.isHome()    // Home tile purpose
                && !next.isHome()       // Home tile purpose
                && !current.hasConnectionTo(next)
                && current.isExclusive() == next.isExclusive();
    }

    private static void connectDefaultGoal(Board board) {
        Tile goal = board.getTile(5, 5);

        Tile[] goalEnds = {
                board.getTile(4, 5),
                board.getTile(5, 4),
                board.getTile(6, 5),
                board.getTile(5, 6),
        };

        for (Tile end : goalEnds) {
            end.connectNext(goal);
            goal.connectPrevious(end);
        }
    }

    private static void createPiece(Board board, PlayerId player, Tile tile) {
        Piece piece = new Piece(player, tile);
        tile.setOccupant(piece);
        board.addPiece(piece);
    }

    private static void createDefaultPlayerPieces(Board board, PlayerId player, int startX, int startY) {
        for (int y = startY; y < startY + 2; y++) {
            for (int x = startX; x < startX + 2; x++) {
                Tile homeTile = board.getTile(x, y);
                createPiece(board, player, homeTile);
            }
        }
    }
}
    
    

