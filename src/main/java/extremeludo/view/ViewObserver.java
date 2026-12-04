package extremeludo.view;

import extremeludo.model.Piece;
import extremeludo.model.Tile;

public interface ViewObserver {
    void onPieceClick(Piece piece);
    void onTileClick(Tile tile);
    void onRollButtonClick();
}
