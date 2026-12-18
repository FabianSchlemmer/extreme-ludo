package extremeludo.model;
import com.badlogic.gdx.math.MathUtils;

public class Die {
    // default die has 6 sides
    private int sides = 6;
    private int rolled;

    public int roll() {
        rolled = MathUtils.random(1, sides);
        return rolled;
    }

    public int getRoll() { return rolled; }

    public void setSides(int sides) {
        this.sides = sides;
    }

    public int getSides() { return sides; }
}
