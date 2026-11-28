package extremeludo.model;

public interface PieceObserver {
    void onMove(int prevX, int prevY);
    void onDespawn();
}
