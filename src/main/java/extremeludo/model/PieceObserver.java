package extremeludo.model;

public interface PieceObserver {
    void onMove(int prevX, int prevY);
    void onSelect();
    void onDeselect();
    void onDespawn();
}
