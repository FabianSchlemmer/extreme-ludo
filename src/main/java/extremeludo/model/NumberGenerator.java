package extremeludo.model;
import java.util.Random;

public class NumberGenerator {
    private Random diceThrow = new Random();

    public int generate(int low, int high){
        System.out.println(diceThrow.nextInt(low,high));
        return diceThrow.nextInt(low,high);
    }
}
