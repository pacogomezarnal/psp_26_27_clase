package io.github.some_example_name;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    //Clases para manejar el sprite camioneta
    private float velocidadCamioneta = 400f;
    private Texture camionetaImg;
    private Sprite camionetaSprite;



    @Override
    public void create() {
        batch = new SpriteBatch();
        //CAMIONETA
        camionetaImg = new Texture("camionetaD.png");
        camionetaSprite = new Sprite(camionetaImg);
        //Cambiar tamaño y posicion de la camioneta
        camionetaSprite.setSize(128,128);
        camionetaSprite.setPosition(10,10);

    }

    @Override
    public void render() {
        //Pinta el color del fondo
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        //Velocidad de la camioneta
        float delta = Gdx.graphics.getDeltaTime();
        float desplazamiento = velocidadCamioneta * delta;

        //Capturamos evento de teclas
        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT))
        {
            camionetaSprite.translateX(desplazamiento);
        }
        if(Gdx.input.isKeyPressed(Input.Keys.LEFT))
        {
            camionetaSprite.translateX(-desplazamiento);
        }

        //REPINTA EN CADA FRAME
        batch.begin();
        camionetaSprite.draw(batch);
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        camionetaImg.dispose();
    }
}
