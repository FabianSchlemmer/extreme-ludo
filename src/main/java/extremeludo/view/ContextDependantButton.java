package extremeludo.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class ContextDependantButton {
    private float x;
    private float y;
    private float radius;
    private String label;
    private GlyphLayout layout;
    private final float OUTLINEMARGIN = 2;

    public ContextDependantButton(float screenX, float screenY, float radius, String label) {
        x = screenX;
        y = screenY;
        this.radius = radius;
        this.label = label;
        layout = new GlyphLayout();
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isOverlapping(int screenX, int screenY) {
        //The buttons middle point
        float dx = screenX - x;
        float dy = screenY - y;

        // math formula for checking if a point is in a circle, x^2 + y^2 <= r^2
        return dx * dx + dy * dy <= radius * radius;
    }

    public void draw(ShapeRenderer shapes) {
        shapes.setColor(Color.BLACK);
        shapes.circle(x, y, radius + OUTLINEMARGIN);

        shapes.setColor(Color.LIME);
        shapes.circle(x, y, radius);
    }

    public void drawButtonText(SpriteBatch sprites, BitmapFont font) {
        layout.setText(font, label);
        font.draw(sprites, layout, x - layout.width / 2, y + layout.height / 2);
    }
}
