package extremeludo.view;

import com.badlogic.gdx.graphics.Color;
import extremeludo.model.PlayerId;
import extremeludo.model.Tile;

public class Palette {
    private final Color[] primaryPlayerColors;
    private final Color[] secondaryPlayerColors;
    private final Color goalColor;
    private final Color basicTileColor;

    /// primaryPlayerColors: Used for pieces, goal- and home tiles
    /// secondaryPlayerColors: Used for the spawn tile
    /// goalColor: Used for the central goal tile
    /// basicTileColor: Used for any tiles that do not fit previous categories
    public Palette(Color[] primaryPlayerColors, Color[] secondaryPlayerColors, Color goalColor, Color basicTileColor) {
        this.primaryPlayerColors = primaryPlayerColors;
        this.secondaryPlayerColors = secondaryPlayerColors;
        this.goalColor = goalColor;
        this.basicTileColor = basicTileColor;
    }

    public Color getPrimaryPlayerColor(PlayerId player) { return primaryPlayerColors[player.ordinal()]; }

    public Color getSecondaryPlayerColor(PlayerId player) { return secondaryPlayerColors[player.ordinal()]; }

    public Color getGoalColor() { return goalColor; }

    public Color getBasicTileColor() { return basicTileColor; }

    public Color inferTileColor(Tile tile) {
        return switch (tile.getType()) {
            case P1_START -> getSecondaryPlayerColor(PlayerId.P1);
            case P1_EXCLUSIVE, P1_HOME -> getPrimaryPlayerColor(PlayerId.P1);
            case P2_START -> getSecondaryPlayerColor(PlayerId.P2);
            case P2_EXCLUSIVE, P2_HOME -> getPrimaryPlayerColor(PlayerId.P2);
            case P3_START -> getSecondaryPlayerColor(PlayerId.P3);
            case P3_EXCLUSIVE, P3_HOME -> getPrimaryPlayerColor(PlayerId.P3);
            case P4_START -> getSecondaryPlayerColor(PlayerId.P4);
            case P4_EXCLUSIVE, P4_HOME -> getPrimaryPlayerColor(PlayerId.P4);
            case GOAL -> getGoalColor();
            default -> getBasicTileColor();
        };
    }
}
