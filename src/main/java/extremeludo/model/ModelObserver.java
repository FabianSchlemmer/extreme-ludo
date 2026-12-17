package extremeludo.model;

public interface ModelObserver {
    void onDieRoll(PlayerId player, int result);
    void onTurnStart(PlayerId player);
    void onTurnEnd(PlayerId player);
}
