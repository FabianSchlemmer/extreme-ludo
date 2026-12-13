package extremeludo.model;

public enum PlayerId {
    P1,
    P2,
    P3,
    P4;

    private static final PlayerId[] PLAYERS = values();

    public PlayerId next() {
        return PLAYERS[(ordinal() + 1) % PLAYERS.length];
    }
}
