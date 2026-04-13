package com.exempleclasse;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.ui.Image;


/**
 * Una gota, un actor de tipus Image
 */
public class Asteroire extends Image {

    /**
     * El constructor rep per paràmetre la textura de la asteroire, que es passa al constructor de
     * la sueprclasse Image. Estableix la posició inicial de del asterorie en tots els bordes de la pantalla
     * aleatòriament i es dirigeix cap a la posició de Earth.
     * @param texture textura amb la imatge de la gota carregada
     * @param earthX posició X de Earth
     * @param earthY posició Y de Earth
     */
    public Asteroire(Texture texture, float earthX, float earthY) {
        super(texture);
        setSize(64, 64);

        // Escollim aleatòriament de quin costat ve la gota
        int side = MathUtils.random(0, 3);
        float startX, startY;

        switch(side) {
            case 0: // Des de la part superior
                startX = MathUtils.random(0, 800-64);
                startY = 480-64;
                break;
            case 1: // Des de la dreta
                startX = 800-64;
                startY = MathUtils.random(0, 480-64);
                break;
            case 2: // Des de la part inferior
                startX = MathUtils.random(0, 800-64);
                startY = 0;
                break;
            case 3: // Des de l'esquerra
                startX = 0;
                startY = MathUtils.random(0, 480-64);
                break;
            default:
                startX = 0;
                startY = 0;
        }

        setPosition(startX, startY);
    }

    /**
     * Si el asterorie sortis de la pantalla s'eliminaria
     * @param delta
     */
    @Override
    public void act(float delta) {
        super.act(delta);
        // Eliminem el asteroire si surt completament de la pantalla
        if ( getX() < -64 || getX() > 800 || getY() < -64 || getY() > 480 )
            getParent().removeActor(this);
    }

    /**
     * Comprova si el asteroire ha tocat la terra
     * @param earth la tarra
     * @return cert si ha entrat, fals en cas contrari
     */
    public boolean inEarth(Earth earth) {
        // Calculem els rectangles de col·lisió dels dos objectes
        Rectangle rectangleDroplet = new Rectangle(getX(), getY(), getWidth(), getHeight());
        Rectangle rectangleBucket = new Rectangle(earth.getX(), earth.getY(), earth.getWidth(), earth.getHeight());
        //El mètode overlaps indica si hi ha solapament entre els dos rectangles calculats
        return rectangleDroplet.overlaps(rectangleBucket);
    }
}
