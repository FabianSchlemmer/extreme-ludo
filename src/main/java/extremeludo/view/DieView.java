package extremeludo.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class DieView {
    private boolean rollingDice = false;
    private static int changingDiceNumber = 1;
    private static int finalDiceNumber; 
    private static float animationIntervalDice; 
    private static final float DICE_ANIMATION_SPEED = 0.2f; 
    private static final float DICE_ANIMATION_DURATION = 2f; 
    private static float totalAnimationTime; 

    //Dice position
    private final float DIE_X = 560;
    private final float DIE_Y = 80;

    //Dice size
    private static final float diceSize = 100;

    public DieView() {
    }

    public void display(ShapeRenderer shapes){
        updateDiceAnimation();

        drawDice(changingDiceNumber, shapes);
    }

    public void drawResultText(SpriteBatch sprites, BitmapFont font){

        String diceNumberText = "You rolled an: " + String.valueOf(finalDiceNumber);

        font.draw(sprites, diceNumberText, DIE_X - 100, DIE_Y + 100);
    }

    public void diceStartRolling(int diceResult){
        finalDiceNumber = diceResult;
        rollingDice = true;
        animationIntervalDice = 0;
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
            animationIntervalDice += deltaTime;

            // checks if the alloved animation duration have been reached
            if(totalAnimationTime >= DICE_ANIMATION_DURATION){
                changingDiceNumber = finalDiceNumber;
                rollingDice = false;
                //showDiceResult = true;
            }

            else if (animationIntervalDice >= DICE_ANIMATION_SPEED){
                animationIntervalDice = 0;
                changingDiceNumber ++;

                if(changingDiceNumber > 6){
                    changingDiceNumber = 1;
                }
            }
        }
    }
}
