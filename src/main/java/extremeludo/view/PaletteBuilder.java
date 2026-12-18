package extremeludo.view;

import com.badlogic.gdx.graphics.Color;
import extremeludo.model.PlayerId;

public class PaletteBuilder {
    // Defaults; can be overwritten with setters
    private Color[] primaryPlayerColors = new Color[] { Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW };
    private Color[] secondaryPlayerColors = new Color[] {
            new Color(1f, 0.6f, 0.6f, 1f),
            new Color(0.4f, 0.4f, 1f, 1f),
            new Color(0.4f, 1f, 0.4f, 1f),
            new Color(1f, 1f, 0.4f, 1f)
    };
    private Color goalColor = Color.BLACK;
    private Color basicTileColor = Color.WHITE;

    public Palette build() {
        return new Palette(primaryPlayerColors, secondaryPlayerColors, goalColor, basicTileColor);
    }

    public PaletteBuilder setPlayerColor(PlayerId player, Color primary, Color secondary) {
        primaryPlayerColors[player.ordinal()] = primary;
        secondaryPlayerColors[player.ordinal()] = secondary;
        return this;
    }

    public PaletteBuilder setGoalColor(Color goalColor) {
        this.goalColor = goalColor;
        return this;
    }

    public PaletteBuilder setTileColor(Color basicTileColor) {
        this.basicTileColor = basicTileColor;
        return this;
    }
}
