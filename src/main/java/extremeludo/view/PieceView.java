package extremeludo.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Intersector;

import extremeludo.model.Piece;
import extremeludo.model.PieceObserver;

public class PieceView implements PieceObserver {
    private final static int HEAD_RADIUS = 16;
    // Offsets for the 3 points of the triangle from the center piece position
    private final static int[][] TRIANGLE_POINTS = new int[][]{
            { 0, 35 },
            { -20, -5 },
            { 20, -5 }
    };

    private View view;
    private Piece piece;
    private Color color;
    private Color outlineColor;
    private float x;
    private float y;
    private boolean despawned = false;

    public PieceView(View view, Piece piece, Color color) {
        this.view = view;
        this.piece = piece;
        this.color = color;
        outlineColor = Color.BLACK;
        piece.registerObserver(this);
        updatePosition();
    }

    public Piece getModel() { return piece; }

    @Override
    public void onMove(int prevX, int prevY) {
        updatePosition();
        view.contextButton.enable();
    }

    @Override
    public void onSelect() { outlineColor = Color.GOLD; }

    @Override
    public void onDeselect() { outlineColor = Color.BLACK; }

    @Override
    public void onDespawn() { despawned = true; }

    public boolean isDespawned() { return despawned; }

    public void display(ShapeRenderer shapes) {
        shapes.setColor(outlineColor);
        shapes.triangle(x + TRIANGLE_POINTS[0][0], y + TRIANGLE_POINTS[0][1] + 3,
                        x + TRIANGLE_POINTS[1][0] - 3, y + TRIANGLE_POINTS[1][1] - 2,
                        x + TRIANGLE_POINTS[2][0] + 3, y + TRIANGLE_POINTS[2][1] - 2);
        shapes.circle(x + TRIANGLE_POINTS[0][0], y + TRIANGLE_POINTS[0][1], HEAD_RADIUS + 2);

        shapes.setColor(color);
        shapes.triangle(x + TRIANGLE_POINTS[0][0], y + TRIANGLE_POINTS[0][1],
                        x + TRIANGLE_POINTS[1][0], y + TRIANGLE_POINTS[1][1],
                        x + TRIANGLE_POINTS[2][0], y + TRIANGLE_POINTS[2][1]);
        shapes.circle(x + TRIANGLE_POINTS[0][0], y + TRIANGLE_POINTS[0][1], HEAD_RADIUS);
    }

    public boolean isOverlapping(float screenX, float screenY) {
        // Check for overlap in the triangle part of the piece
        return Intersector.isPointInTriangle(
                screenX, screenY,
                x + TRIANGLE_POINTS[0][0], y + TRIANGLE_POINTS[0][1],
                x + TRIANGLE_POINTS[1][0], y + TRIANGLE_POINTS[1][1],
                x + TRIANGLE_POINTS[2][0], y + TRIANGLE_POINTS[2][1]) ||
                // Check for overlap in the head circle of the piece using pythagoras
                (x + TRIANGLE_POINTS[0][0] - screenX) * (x + TRIANGLE_POINTS[0][0] - screenX) +
                (y + TRIANGLE_POINTS[0][1] - screenY) * (y + TRIANGLE_POINTS[0][1] - screenY) <=
                HEAD_RADIUS * HEAD_RADIUS;
    }

    /*
    public void display(ShapeRenderer shapes) {
        //shapes.setColor(Color.BLACK);
        //shapes.triangle(x, y + 12, x - 16, y - 14, x + 16, y - 14);
        //shapes.circle(x, y + 11, 11);
        shapes.setColor(color);
        shapes.triangle(x, y + 11, x - 15, y - 13, x + 15, y - 13);
        shapes.circle(x, y + 11, 10);
    }
    */

    private void updatePosition() {
        x = View.getScreenX(piece.getX());
        y = View.getScreenY(piece.getY());
    }
}
