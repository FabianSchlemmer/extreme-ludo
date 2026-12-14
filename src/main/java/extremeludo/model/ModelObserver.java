package extremeludo.model;

public interface ModelObserver {
    void onPieceSpawn(Piece piece);
    void onDieRoll(PlayerId player, int result);
    void onTurnStart(PlayerId player);
}
