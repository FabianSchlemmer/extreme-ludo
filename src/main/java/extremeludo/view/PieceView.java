package extremeludo.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import extremeludo.model.Piece;
import extremeludo.model.PieceObserver;

public class PieceView implements PieceObserver {
    private Piece piece;
    private Color color;

    public PieceView(Piece piece, Color color) {
        this.piece = piece;
        this.color = color;
        piece.registerObserver(this);
    }

    @Override
    public void onMove(int prevX, int prevY) {

    }

    @Override
    public void onDespawn() {

    }

    public void display(ShapeRenderer shapes) {
        shapes.setColor(color);
        shapes.triangle(200, 200, 180, 160, 220, 160);
        shapes.circle(200, 200, 16);
    }
}
