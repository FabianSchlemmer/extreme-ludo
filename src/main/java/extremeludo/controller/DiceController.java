package extremeludo.controller;

import extremeludo.model.Model;
import extremeludo.view.RollingView;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class DiceController extends InputAdapter {
    private final Model model;
    private final RollingView rollingView;
    private final SpriteBatch batch;
    private final BitmapFont font;
    private final ShapeRenderer shapes;

    //Roll button size
    private final float buttonX = 80;
    private final float buttonY = 80;
    private final float buttonRadius = 60;


    public DiceController(Model model, RollingView rollingView) {
        this.model = model;
        this.rollingView = rollingView;
        batch = new SpriteBatch();
        font = new BitmapFont();
        shapes = new ShapeRenderer();

        font.setColor(Color.BLACK);
        font.getData().setScale(2f);
    }

    public void update(){
        shapes.begin(ShapeRenderer.ShapeType.Filled);
        drawRollButton();

        shapes.end();
        drawButtonText();
    }

    private void drawRollButton(){

        shapes.setColor(Color.BLACK);
        shapes.circle(buttonX, buttonY, buttonRadius+2);

        shapes.setColor(Color.LIME);
        shapes.circle(buttonX, buttonY, buttonRadius);
    }
    
    private void drawButtonText(){
        batch.begin();
        font.draw(batch, "Roll", 60, 90);
        batch.end();
    }


     public boolean touchDown(int screenX, int screenY, int pointer, int button){
        // if pressed on "Roll"-button, it rolls dice with visuals and mechanics. 
        if(rollingView.isRollButtonClicked(screenX, screenY)){
            int result = model.rollDice();

            rollingView.diceStartRolling(result);
            return true;
        }

        if(rollingView.isDiceResultClicked(screenX, screenY)){
            rollingView.hideResult();
            return true;
        }

        return false;
    }
}
