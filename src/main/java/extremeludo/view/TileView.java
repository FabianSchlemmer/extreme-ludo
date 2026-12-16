package extremeludo.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import extremeludo.model.Tile;

public class TileView {
    private View view;
    private Tile tile;

    private Color color;
    private float screenX;
    private float screenY;

    private float radius;
    private final float BORDER_THICKNESS = 4;

    public TileView(View view, Tile tile, Color color, float screenX, float screenY) {
        this.view = view;
        this.tile = tile;

        this.color = color;
        this.screenX = screenX;
        this.screenY = screenY;

        radius = view.getSpacing() / 3;
    }

    public Tile getModel() { return tile; }

    public void display(ShapeRenderer shapes) {
        radius = view.getSpacing() / 3;
        shapes.setColor(Color.BLACK);
        shapes.circle(screenX, screenY, radius + BORDER_THICKNESS);
        shapes.setColor(color);
        shapes.circle(screenX, screenY, radius);
    }

    public boolean isOverlapping(float screenX, float screenY) {
        float x = view.getScreenX(tile.getX());
        float y = view.getScreenY(tile.getY());
        return (x - screenX) * (x - screenX) + (y - screenY) * (y - screenY) <= radius * radius;
    }
}
