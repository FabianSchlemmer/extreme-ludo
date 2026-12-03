package extremeludo.model;

public class Dice {
    private int sides = 7;
    private NumberGenerator numberGenerator;


    public int roll(){
        return new NumberGenerator().generate(1, sides);
    }

    public int getSides(){
        return sides;
    }
}
