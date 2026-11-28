package extremeludo.view;

import com.badlogic.gdx.graphics.Color;
import extremeludo.model.PlayerId;

public class Palette {
    private Color[] playerColors = new Color[4];

    public Palette(Color p1, Color p2, Color p3, Color p4) {
        playerColors[0] = p1;
        playerColors[1] = p2;
        playerColors[2] = p3;
        playerColors[3] = p4;
    }

    public Color getPlayerColor(PlayerId player) { return playerColors[player.ordinal()]; }
}