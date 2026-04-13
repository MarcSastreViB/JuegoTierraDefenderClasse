package com.exempleclasse;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;


public class GameScreen implements Screen {
    final Main game;
    final Stage stage;
    final AssetManager assetManager = new AssetManager();

    Music rainMusic;
    Earth earth;
    Moon moon;
    Texture fons;
    Texture heartTexture;
    AsteroireHandler asterories;

    private static final float MOON_ORBIT_RADIUS = 90f;
    private static final int SCORE_PER_DESTROYED = 50;
    private static final int MAX_LIVES = 3;

    int score;
    int lives;
    boolean gameOver;

    public GameScreen(final Main game) {
        this.game = game;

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

        rainMusic = assetManager.get(AssetDescriptors.music);
        rainMusic.setLooping(true);
        fons = assetManager.get(AssetDescriptors.background);
        heartTexture = assetManager.get(AssetDescriptors.heartTexture);


        // Creem el grup d'actors que gestionarà els asterories
        asterories = new AsteroireHandler(assetManager);

        // Creem la lluna i la terra
        earth = new Earth(assetManager.get(AssetDescriptors.bucketTexture));
        moon = new Moon(assetManager.get(AssetDescriptors.moonTexture));

        float earthCenterX = earth.getX() + earth.getWidth() / 2f;
        float earthCenterY = earth.getY() + earth.getHeight() / 2f;
        moon.updateOrbit(earthCenterX, earthCenterY, MOON_ORBIT_RADIUS, 0f, 0f);

        // Assignem Earth al gestor de asterories
        asterories.setEarth(earth);

        // Afegim els actors a l'escena
        stage.addActor(asterories);
        stage.addActor(earth);
        stage.addActor(moon);

        score = 0;
        lives = MAX_LIVES;
        gameOver = false;

        //Assignem com a gestor d'entrada una instància de la classe InputHandler
        Gdx.input.setInputProcessor(new InputHandler(this));

        // start the playback of the background music
        // when the screen is shown
        rainMusic.setVolume(0.6f);
        rainMusic.play();
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);

        // Recalcula la posicion de la luna en torno a la Tierra para este frame.
        float earthCenterX = earth.getX() + earth.getWidth() / 2f;
        float earthCenterY = earth.getY() + earth.getHeight() / 2f;
        moon.updateOrbit(earthCenterX, earthCenterY, MOON_ORBIT_RADIUS, 0f, 0f);

        if (!gameOver) {
            // Puntuamos por meteoritos destruidos por la luna.
            int destroyedByMoon = asterories.destroyAsteroiresWithMoon(moon);
            score += destroyedByMoon * SCORE_PER_DESTROYED;

            // Si un meteoro impacta la Tierra, se pierde vida; a 0 vidas termina la partida.
            int hitsToEarth = asterories.collectAsteroires(earth);
            if (hitsToEarth > 0) {
                lives = Math.max(0, lives - hitsToEarth);
                if (lives == 0) {
                    gameOver = true;
                    rainMusic.stop();
                }
            }
        }

        game.batch.setProjectionMatrix(stage.getCamera().combined);
        game.batch.begin();
        game.batch.draw(fons, 0, 0, stage.getViewport().getWorldWidth(), stage.getViewport().getWorldHeight());
        game.batch.end();

        // Al terminar la partida, congelamos los actores para que no se muevan
        // y para que el AsteroireHandler deje de generar meteoritos.
        if (!gameOver) {
            stage.act(delta);
        }
        // Stage.draw invoca internamente el draw de cada actor de la escena.
        stage.draw();

        drawHud();

        if (gameOver && Gdx.input.justTouched()) {
            game.setScreen(new MainMenuScreen(game));
            dispose();
        }
    }

    private void drawHud() {
        float worldWidth = stage.getViewport().getWorldWidth();
        float worldHeight = stage.getViewport().getWorldHeight();

        game.batch.setProjectionMatrix(stage.getCamera().combined);
        game.batch.begin();

        game.font.setColor(Color.WHITE);
        game.font.draw(game.batch, "Puntos: " + score, 20f, worldHeight - 20f);

        float heartSize = 30f;
        float heartSpacing = 10f;
        float totalHeartsWidth = (heartSize * MAX_LIVES) + (heartSpacing * (MAX_LIVES - 1));
        float startX = worldWidth - totalHeartsWidth - 20f;
        float y = worldHeight - heartSize - 16f;

        // Muestra las vidas restantes con corazones atenuados cuando estan perdidas.
        for (int i = 0; i < MAX_LIVES; i++) {
            float alpha = i < lives ? 1f : 0.25f;
            game.batch.setColor(1f, 1f, 1f, alpha);
            game.batch.draw(heartTexture, startX + i * (heartSize + heartSpacing), y, heartSize, heartSize);
        }
        game.batch.setColor(Color.WHITE);

        if (gameOver) {
            game.titleFont.setColor(new Color(1f, 0.35f, 0.35f, 1f));
            game.titleFont.draw(game.batch, "GAME oVEO", 0f, worldHeight / 2f + 35f, worldWidth, Align.center, false);
            game.font.setColor(Color.WHITE);
            game.font.draw(game.batch, "Clica per tornar al menú", 0f, worldHeight / 2f - 10f, worldWidth, Align.center, false);
        }

        game.batch.end();
    }

    public boolean moveMoonOnOrbit(int screenX, int screenY) {
        if (gameOver) {
            return false;
        }

        // Convierte coordenadas de pantalla a mundo para apuntar la orbita correctamente.
        Vector3 touch = stage.getCamera().unproject(new Vector3(screenX, screenY, 0));
        float earthCenterX = earth.getX() + earth.getWidth() / 2f;
        float earthCenterY = earth.getY() + earth.getHeight() / 2f;

        moon.setAngleFromWorldPosition(earthCenterX, earthCenterY, touch.x, touch.y);
        moon.updateOrbit(earthCenterX, earthCenterY, MOON_ORBIT_RADIUS, 0f, 0f);
        return true;
    }

    private void loadAssets() {
        assetManager.load(AssetDescriptors.bucketTexture);
        assetManager.load(AssetDescriptors.asterorieTexture);
        assetManager.load(AssetDescriptors.moonTexture);
        assetManager.load(AssetDescriptors.heartTexture);
        assetManager.load(AssetDescriptors.background);
        assetManager.load(AssetDescriptors.asteroireSound);
        assetManager.load(AssetDescriptors.music);
        assetManager.finishLoading();
    }

    @Override
    public void resize(int width, int height) {
        game.viewport.update(width, height, true);
        stage.getViewport().update(width, height, true);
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
