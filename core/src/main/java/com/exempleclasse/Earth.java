package com.exempleclasse;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Image;

/**
 * La galleda, un actor de tipus image
 */
public class Earth extends Image {

    /**
     * El constructor carrega la textura i crida al constructor de la superclasse Image
     * Estableix la seva posició centrada en la pantalla
     */
    public Earth(Texture texture) {
        super(texture);
        setPosition(800 / 2 - 100 / 2, 480 / 2 - 100 / 2);
        setSize(60, 60);
    }


}
