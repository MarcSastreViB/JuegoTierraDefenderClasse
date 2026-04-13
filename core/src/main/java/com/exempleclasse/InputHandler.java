package com.exempleclasse;

import com.badlogic.gdx.InputProcessor;

/**
 * Ës la classe que processa l'entrada
 */
public class InputHandler implements InputProcessor {
    private GameScreen gameScreen;


    public InputHandler(GameScreen gameScreen) {
        this.gameScreen = gameScreen;
    }

    @Override
    public boolean keyDown(int keycode) {
        return false;
    }

    @Override
    public boolean keyUp(int keycode) {
        return false;
    }

    @Override
    public boolean keyTyped(char character) {
        return false;
    }

    /**
     * Aquest mètode es crida en tocar la pantalla
     * @param screenX posició horitzontal, en píxels
     * @param screenY posició vertical, en píxels
     * @param pointer
     * @param button
     * @return
     */
    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        // En tocar, recolocamos la luna sobre la orbita segun la posicion del dedo.
        return gameScreen.moveMoonOnOrbit(screenX, screenY);
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer)
    {
        // Mientras arrastra, la luna sigue al toque para mantener control continuo.
        return gameScreen.moveMoonOnOrbit(screenX, screenY);
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        return false;
    }
}
