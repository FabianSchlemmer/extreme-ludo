package extremeludo.model;

public class Model {
    private Board board;
    private Dice dice;

    public Model() {
        board = new Board();
        dice = new Dice();
    }

    public void update() {

    }

    public Board getBoard() {
        return board;
    }
    // rolls the dice
    public int rollDice(){
        return dice.roll();
    }
}
