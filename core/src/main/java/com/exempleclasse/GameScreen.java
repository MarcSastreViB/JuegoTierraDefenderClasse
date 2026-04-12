package com.exempleclasse;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;


public class GameScreen implements Screen {
    final Main game;
    final Stage stage;
    final AssetManager assetManager = new AssetManager();

    BitmapFont font;
    Music rainMusic;
    Earth earth;
    Moon moon;
    Texture fons;
    DropletHandler raindrops;

    private static final float MOON_ORBIT_RADIUS = 90f;

    int dropsGathered;

    public GameScreen(final Main game) {
        this.game = game;
        font = new BitmapFont();

        OrthographicCamera camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
        // Creem l'escena amb un viewport equivalent a la càmera sencera
        stage = new Stage(new FitViewport(800, 480, camera)) ;
    }

    @Override
    public void show() {
        // Carreguem els assets
        loadAssets();

        // load the drop sound effect and the rain background "music"

        rainMusic = assetManager.get(AssetDescriptors.rainMusic);
        rainMusic.setLooping(true);


        // Creem el grup d'actors que gestionarà les gotes
        raindrops = new DropletHandler(assetManager);

        // Creem el cubell
        earth = new Earth(assetManager.get(AssetDescriptors.earthTexture));
        moon = new Moon(assetManager.get(AssetDescriptors.moonTexture));

        float earthCenterX = earth.getX() + earth.getWidth() / 2f;
        float earthCenterY = earth.getY() + earth.getHeight() / 2f;
        moon.updateOrbit(earthCenterX, earthCenterY, MOON_ORBIT_RADIUS, 0f, 0f);

        // Assignem Earth al gestor de gotes
        raindrops.setEarth(earth);

        // Afegim els actors a l'escena
        stage.addActor(raindrops);
        stage.addActor(earth);
        stage.addActor(moon);

        //Assignem com a gestor d'entrada una instància de la classe InputHandler
        Gdx.input.setInputProcessor(new InputHandler(this));

        // start the playback of the background music
        // when the screen is shown
        rainMusic.play();
    }

    @Override
    public void render(float delta) {
        // Esperem a que estiguin carregats els assets
        while ( !assetManager.update() ) {
            assetManager.getProgress();
        }

        rainMusic = assetManager.get(AssetDescriptors.rainMusic);
        fons = assetManager.get(AssetDescriptors.background);

        ScreenUtils.clear(0, 0, 0.2f, 1);

        // Si alguna gota cau en la galleda incrementem el comptador
        float earthCenterX = earth.getX() + earth.getWidth() / 2f;
        float earthCenterY = earth.getY() + earth.getHeight() / 2f;
        moon.updateOrbit(earthCenterX, earthCenterY, MOON_ORBIT_RADIUS, 0f, 0f);

        raindrops.destroyDropletWithMoon(moon);

        // Si alguna gota cau en la galleda incrementem el comptador
        if ( raindrops.collectDroplet(earth) ) {
            dropsGathered++;
        }

        // Mostrem un missatge de text amb les gotes que s'han recollit
        stage.getBatch().begin();

        stage.getBatch().draw(fons ,0,0);

        //System.out.println(game.font.getColor());
        font.draw(stage.getBatch(), "Drops gathered " + dropsGathered, 10,460);
        stage.getBatch().end();

        stage.act(delta);
        // A continuació dibuixem l'escena, el mètode draw cridarà als mètodes draw de tots els actors
        stage.draw();
    }

    public boolean moveMoonOnOrbit(int screenX, int screenY) {
        Vector3 touch = stage.getCamera().unproject(new Vector3(screenX, screenY, 0));
        float earthCenterX = earth.getX() + earth.getWidth() / 2f;
        float earthCenterY = earth.getY() + earth.getHeight() / 2f;

        moon.setAngleFromWorldPosition(earthCenterX, earthCenterY, touch.x, touch.y);
        moon.updateOrbit(earthCenterX, earthCenterY, MOON_ORBIT_RADIUS, 0f, 0f);
        return true;
    }

    private void loadAssets() {
        assetManager.load(AssetDescriptors.earthTexture);
        assetManager.load(AssetDescriptors.asteroireTexture);
        assetManager.load(AssetDescriptors.moonTexture);
        assetManager.load(AssetDescriptors.background);
        assetManager.load(AssetDescriptors.asteroireSound);
        assetManager.load(AssetDescriptors.rainMusic);
        assetManager.finishLoading();
    }

    @Override
    public void resize(int width, int height) {
        game.viewport.update(width, height, true);
    }

    @Override
    public void hide() {
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void dispose() {
        assetManager.dispose();
    }
}
