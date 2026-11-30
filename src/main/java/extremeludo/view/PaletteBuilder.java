package extremeludo.view;

import com.badlogic.gdx.graphics.Color;
import extremeludo.model.PlayerId;

public class PaletteBuilder {
    private Color[] playerColors = new Color[] { Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW };

    public Palette build() {
        return new Palette(playerColors[0], playerColors[1], playerColors[2], playerColors[3]);
    }

    public PaletteBuilder setPlayerColor(PlayerId player, Color color) {
        playerColors[player.ordinal()] = color;
        return this;
    }
}
