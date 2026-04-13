package com.exempleclasse;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;

public class SplashScreen implements Screen {

    // Temps minim visible per evitar un salt brusc al iniciar
    private static final float SPLASH_DURATION_SECONDS = 1.5f;

    private final Main game;
    private Texture splashTexture;
    private float elapsed;

    public SplashScreen(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        // Intentem mostrar el GIF solicitat; si no es pot decodificar, utilitzem un fallback segur.
        try {
            splashTexture = new Texture(Gdx.files.internal("earth.png"));
        } catch (GdxRuntimeException ex) {
            splashTexture = new Texture(Gdx.files.internal("libgdx.png"));
        }
        elapsed = 0f;
    }

    @Override
    public void render(float delta) {
        elapsed += delta;

        // Netejem y dibuixem una pantalla de carga simple sentrada en el viewport del joc.
        ScreenUtils.clear(0.02f, 0.03f, 0.06f, 1f);
        game.viewport.apply();
        game.batch.setProjectionMatrix(game.viewport.getCamera().combined);

        float worldWidth = game.viewport.getWorldWidth();
        float worldHeight = game.viewport.getWorldHeight();

        float logoWidth = 220f;
        float logoHeight = 220f;
        float logoX = (worldWidth - logoWidth) / 2f;
        float logoY = (worldHeight - logoHeight) / 2f + 20f;

        game.batch.begin();
        game.batch.draw(splashTexture, logoX, logoY, logoWidth, logoHeight);

        game.font.setColor(Color.WHITE);
        game.font.draw(game.batch, "Cargando...", 0f, 70f, worldWidth, Align.center, false);
        game.batch.end();

        // Transisió menu cuant acabi el temps de splash o amb un toc de l'usuari.
        if (elapsed >= SPLASH_DURATION_SECONDS || Gdx.input.justTouched()) {
            game.setScreen(new MainMenuScreen(game));
            dispose();
        }
    }

    @Override
    public void resize(int width, int height) {
        game.viewport.update(width, height, true);
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        if (splashTexture != null) {
            splashTexture.dispose();
            splashTexture = null;
        }
    }
}
