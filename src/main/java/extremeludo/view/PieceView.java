package extremeludo.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import extremeludo.model.Piece;
import extremeludo.model.PieceObserver;

public class PieceView implements PieceObserver {
    private Piece piece;
    private Color color;
    private float x;
    private float y;

    public PieceView(Piece piece, Color color) {
        this.piece = piece;
        this.color = color;
        piece.registerObserver(this);
        updatePosition();
    }

    @Override
    public void onMove(int prevX, int prevY) {

    }

    @Override
    public void onDespawn() {

    }

    public void display(ShapeRenderer shapes) {
        shapes.setColor(Color.BLACK);
        shapes.triangle(x, y + 38, x - 23, y - 7, x + 23, y - 7);
        shapes.circle(x, y + 35, 18);
        shapes.setColor(color);
        shapes.triangle(x, y + 35, x - 20, y - 5, x + 20, y - 5);
        shapes.circle(x, y + 35, 16);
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
