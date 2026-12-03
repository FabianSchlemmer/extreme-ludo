package extremeludo.model;
import com.badlogic.gdx.math.MathUtils;

public class Dice {
    private int sides = 6;
    private int diceNumberAfterRoll;

    public int roll(){
        diceNumberAfterRoll = MathUtils.random(1, sides);
        return diceNumberAfterRoll;
    }

    public int getDiceRollNumber(){
        return diceNumberAfterRoll;
    }

    public int getSides(){
        return sides;
    }
}
