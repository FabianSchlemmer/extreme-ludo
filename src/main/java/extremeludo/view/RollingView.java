/*package extremeludo.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class RollingView implements Disposable {

    private final ShapeRenderer shapes;
    private final SpriteBatch batch;
    private final BitmapFont font;

    private boolean rollingDice = false;
    private boolean showDiceResult = false;
    private int currentDiceNumber = 1; //Dice number that changes during the animation
    private int finalDiceNumber; // The number the user rolls
    private float animationTimeDice; //Interval between dice number changes. 
    private float animationDiceSpeed = 0.2f; //how often the dice should change number during the animation
    private float animationDuration = 2f; // How long the aninmations goes on
    private float totalAnimationTime; //How long the animation have gone on for

    //The circle button for roll
    private float centerX = 80;
    private float centerY = 80;
    private float circleRadius = 60;

    //Dice position
    private float diceX = 200;
    private float diceY = 80;

    //Dice size
    private float diceSize = 100;

    public RollingView(){
        shapes = new ShapeRenderer();
        batch = new SpriteBatch();
        font = new BitmapFont();

        font.setColor(Color.BLACK);
        font.getData().setScale(2f);
    }

    public void update(){
        updateDiceAnimation();

        shapes.begin(ShapeRenderer.ShapeType.Filled);

        if(rollingDice || showDiceResult){
            drawDice(currentDiceNumber);
        }
        shapes.end();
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
                showDiceResult = true;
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

    private void drawDice(int diceNumber){
        float dotRadius = 5;

        // Draws the number of what the user got from the roll
        drawResultText();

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

    private void drawResultText(){
        batch.begin();

        String diceNumberText = "You rolled an: " +String.valueOf(finalDiceNumber);

        font.draw(batch, diceNumberText, diceX-100, diceY +100);
        batch.end();
    }

    public boolean isRollButtonClicked(int mouseX, int mouseY){
        //The mouse position
        float x = mouseX;
        float y = Gdx.graphics.getHeight() - mouseY;

        //The buttons middle point
        float dx = x-centerX;
        float dy = y-centerY;

        // math formula for checking if a point is in a circle, x^2 + y^2 <= r^2
        boolean insideCircle = dx*dx +dy*dy <= circleRadius *circleRadius;

        return !rollingDice && !showDiceResult && insideCircle;
    } 

    public void diceStartRolling(int diceResult){
        finalDiceNumber = diceResult;
        rollingDice = true;
        showDiceResult = false;
        animationTimeDice = 0;
        totalAnimationTime = 0;
    }

    public boolean isDiceResultClicked(int mouseX, int mouseY){
        float screenY = Gdx.graphics.getHeight() - mouseY;

        return showDiceResult && 
        mouseX >= diceX - diceSize/2 && //if click is to the right of leftcorner 
        mouseX <= diceX + diceSize/2 && //if click is to the left of rightcorner
        screenY >= diceY -diceSize/2 && //if click is above bottom 
        screenY <= diceY + diceSize/2; //if click is under top. 
    }

    public void hideResult(){
        showDiceResult = false;
   }

   @Override 
   public void dispose(){
    shapes.dispose();
    batch.dispose();
    font.dispose();
   }
}
*/
