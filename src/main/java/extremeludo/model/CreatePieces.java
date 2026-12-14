package extremeludo.model;

public class CreatePieces {

    private static void createPlayerPieces(Model model, PlayerId player, int startX, int startY){
        for(int y = 0; y <2; y++){
            for(int x = 0; x < 2; x++){

                Tile homeTile = model.getBoard().getTile(
                    startX + x, startY + y
                );
                model.createPiece(player, homeTile);
            }
        }
    }
    
    public static void createHomePieces(Model model){
        Board board = model.getBoard();
        //top left
       createPlayerPieces(model, PlayerId.P1, board.getP1HomeX(), board.getP1HomeY());
        //top right
       createPlayerPieces(model, PlayerId.P2, board.getP2HomeX(), board.getP2HomeY());
        //bottom left
       createPlayerPieces(model, PlayerId.P3, board.getP3HomeX(), board.getP3HomeY());
        //bottom right
       createPlayerPieces(model, PlayerId.P4, board.getP4HomeX(), board.getP4HomeY());
    }
}
    
    

