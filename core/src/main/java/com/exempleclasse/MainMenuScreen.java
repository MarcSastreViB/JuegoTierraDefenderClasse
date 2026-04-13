package com.exempleclasse;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;

public class MainMenuScreen implements Screen {

    final Main game;


    public MainMenuScreen(final Main game) {
        this.game = game;
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.03f, 0.06f, 0.12f, 1f);

        game.viewport.apply();
        game.batch.setProjectionMatrix(game.viewport.getCamera().combined);

        float worldWidth = game.viewport.getWorldWidth();
        float worldHeight = game.viewport.getWorldHeight();

        // Menu principal: titulo, instrucciones y llamada a la accion.
        game.batch.begin();
        game.titleFont.setColor(Color.WHITE);
        game.font.setColor(new Color(0.85f, 0.93f, 1f, 1f));

        game.titleFont.draw(game.batch, "Terra DefendeO", 0f, worldHeight - 80f, worldWidth, Align.center, false);
        game.font.draw(game.batch, "Orbita la lluna amb el teu dit", 0f, worldHeight - 150f, worldWidth, Align.center, false);
        game.font.draw(game.batch, "Protegeix la terra amb la lluna", 0f, worldHeight - 190f, worldWidth, Align.center, false);
        game.font.draw(game.batch, "Clica per començar", 0f, 76f, worldWidth, Align.center, false);

        game.batch.end();

        // El primer toc inicia una partida nova.
        if (Gdx.input.isTouched()) {
            game.setScreen(new GameScreen(game));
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

    }

}
