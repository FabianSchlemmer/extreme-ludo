package extremeludo.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class DieView {
    private boolean rollingDice = false;
    //private boolean showDiceResult = true;
    private static int currentDiceNumber = 1; //Dice number that changes during the animation
    private static int finalDiceNumber; // The number the user rolls
    private static float animationTimeDice; //Interval between dice number changes.
    private static final float animationDiceSpeed = 0.2f; //how often the dice should change number during the animation
    private static final float animationDuration = 2f; // How long the aninmations goes on
    private static float totalAnimationTime; //How long the animation have gone on for

    //Dice position
    private final float DIE_X = 200;
    private final float DIE_Y = 80;

    //Dice size
    private static final float diceSize = 100;

    public DieView() {
    }

    public void display(ShapeRenderer shapes){
        updateDiceAnimation();

        drawDice(currentDiceNumber, shapes);
    }

    public void drawResultText(SpriteBatch sprites, BitmapFont font){

        String diceNumberText = "You rolled an: " + String.valueOf(finalDiceNumber);

        font.draw(sprites, diceNumberText, DIE_X - 100, DIE_Y + 100);
    }

    public void diceStartRolling(int diceResult){
        finalDiceNumber = diceResult;
        rollingDice = true;
        //showDiceResult = false;
        animationTimeDice = 0;
        totalAnimationTime = 0;
    }


    private void drawDice(int diceNumber, ShapeRenderer shapes){
        float dotRadius = 5;

        //A square behind dice, to make it look more 3d/alive
        shapes.setColor(Color.BLACK);
        shapes.rect(DIE_X - diceSize / 2, DIE_Y - diceSize / 2, diceSize + 3, diceSize + 3);

        //A square, symbolising the white dice
        shapes.setColor(Color.WHITE);
        shapes.rect(DIE_X - diceSize / 2, DIE_Y - diceSize / 2, diceSize, diceSize);

        //Variables for where dots on the dice should be, used together with cases.
        shapes.setColor(Color.BLACK);
        float rightSide = DIE_X - 20;
        float leftSide = DIE_X + 20;
        float top = DIE_Y + 20;
        float bottom = DIE_Y - 20;

        switch(diceNumber){
            case 1:
                shapes.circle(DIE_X, DIE_Y, dotRadius);
                break;
            case 2:
                shapes.circle(leftSide, top, dotRadius);
                shapes.circle(rightSide, bottom, dotRadius);
                break;
            case 3:
                shapes.circle(leftSide, top, dotRadius);
                shapes.circle(DIE_X, DIE_Y, dotRadius);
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
                shapes.circle(DIE_X, DIE_Y, dotRadius);
                shapes.circle(leftSide, bottom, dotRadius);
                shapes.circle(rightSide, bottom, dotRadius);
                break;
            case 6:
                shapes.circle(leftSide, top, dotRadius);
                shapes.circle(rightSide, top, dotRadius);
                shapes.circle(leftSide, DIE_Y, dotRadius);
                shapes.circle(rightSide, DIE_Y, dotRadius);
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
}
