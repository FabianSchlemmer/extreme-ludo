package extremeludo.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Disposable;

public class DieView implements Disposable {
    private final BitmapFont font;

    //Roll button size
    private static final float buttonX = 240;
    private static final float buttonY = 80;
    private static final float buttonRadius = 60;

    private static boolean rollingDice = false;
    //private boolean showDiceResult = true;
    private static int currentDiceNumber = 1; //Dice number that changes during the animation
    private static int finalDiceNumber; // The number the user rolls
    private static float animationTimeDice; //Interval between dice number changes.
    private static final float animationDiceSpeed = 0.2f; //how often the dice should change number during the animation
    private static final float animationDuration = 2f; // How long the aninmations goes on
    private static float totalAnimationTime; //How long the animation have gone on for

    //Dice position
    private static final float diceX = 560;
    private static final float diceY = 80;

    //Dice size
    private static final float diceSize = 100;

    public DieView() {
        font = new BitmapFont();

        font.setColor(Color.BLACK);
        font.getData().setScale(2f);
    }

    public void display(ShapeRenderer shapes){
        drawRollButton(shapes);

        updateDiceAnimation();

        drawDice(currentDiceNumber, shapes);
    }

    public void display(SpriteBatch sprites) {
        drawButtonText(sprites);

        // Draws the number of what the user got from the roll
        drawResultText(sprites);
    }

    private void drawRollButton(ShapeRenderer shapes){

        shapes.setColor(Color.BLACK);
        shapes.circle(buttonX, buttonY, buttonRadius+2);

        shapes.setColor(Color.LIME);
        shapes.circle(buttonX, buttonY, buttonRadius);
    }

    private void drawButtonText(SpriteBatch sprites){
        font.draw(sprites, "Roll", buttonX-20, buttonY+10);
    }

    private void drawDice(int diceNumber, ShapeRenderer shapes){
        float dotRadius = 5;

        //A square behind dice, to make it look more 3d/alive
        shapes.setColor(Color.BLACK);
        shapes.rect(diceX-diceSize/2, diceY-diceSize/2, diceSize+3, diceSize+3);

        //A square, symbolising the white dice
        shapes.setColor(Color.WHITE);
        shapes.rect(diceX-diceSize/2, diceY-diceSize/2, diceSize, diceSize);

        //Variables for where dots on the dice should be, used together with cases.
        shapes.setColor(Color.BLACK);
        float rightSide = diceX-20;
        float leftSide = diceX+20;
        float top = diceY+20;
        float bottom = diceY-20;

        switch(diceNumber){
            case 1:
                shapes.circle(diceX, diceY, dotRadius);
                break;
            case 2:
                shapes.circle(leftSide, top, dotRadius);
                shapes.circle(rightSide, bottom, dotRadius);
                break;
            case 3:
                shapes.circle(leftSide, top, dotRadius);
                shapes.circle(diceX, diceY, dotRadius);
                shapes.circle(rightSide, bottom, dotRadius);
                break;
            case 4:
                shapes.circle(leftSide, top, dotRadius);
                shapes.circle(rightSide, top, dotRadius);
                shapes.circle(leftSide, bottom, dotRadius);
                shapes.circle(rightSide, bottom, dotRadius);
                break;
            case 5:
                shapes.circle(leftSide, top, dotRadius);
                shapes.circle(rightSide, top, dotRadius);
                shapes.circle(diceX, diceY, dotRadius);
                shapes.circle(leftSide, bottom, dotRadius);
                shapes.circle(rightSide, bottom, dotRadius);
                break;
            case 6:
                shapes.circle(leftSide, top, dotRadius);
                shapes.circle(rightSide, top, dotRadius);
                shapes.circle(leftSide, diceY, dotRadius);
                shapes.circle(rightSide, diceY, dotRadius);
                shapes.circle(leftSide, bottom, dotRadius);
                shapes.circle(rightSide, bottom, dotRadius);
                break;
        }
    }

    private void updateDiceAnimation(){
        if(rollingDice){
            float deltaTime = Gdx.graphics.getDeltaTime(); //Makes it so the dice changes numbers indepent from frames.

            totalAnimationTime += deltaTime;
            animationTimeDice += deltaTime;

            // checks if the alloved animation duration have been reached
            if(totalAnimationTime >= animationDuration){
                currentDiceNumber = finalDiceNumber;
                rollingDice = false;
                //showDiceResult = true;
            }

            else if (animationTimeDice >= animationDiceSpeed){
                animationTimeDice = 0;
                currentDiceNumber ++;

                if(currentDiceNumber > 6){
                    currentDiceNumber = 1;
                }
            }
        }
    }


    private void drawResultText(SpriteBatch sprites){

        String diceNumberText = String.valueOf(finalDiceNumber);

        font.draw(sprites, diceNumberText, diceX, diceY+100);
    }

    public boolean isOverlappingRollButton(int screenX, int screenY) {
        //The buttons middle point
        float dx = screenX - buttonX;
        float dy = screenY - buttonY;

        // math formula for checking if a point is in a circle, x^2 + y^2 <= r^2
        return dx*dx +dy*dy <= buttonRadius * buttonRadius;
    }

    public void diceStartRolling(int diceResult){
        finalDiceNumber = diceResult;
        rollingDice = true;
        //showDiceResult = false;
        animationTimeDice = 0;
        totalAnimationTime = 0;
    }

    @Override
    public void dispose(){
        font.dispose();
    }
}
