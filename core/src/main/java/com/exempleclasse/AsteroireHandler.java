package com.exempleclasse;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.utils.TimeUtils;

import java.util.Iterator;

/**
 * Gestiona els asterories que van apareixent.
 * contindrà els asterories com a actors
 */
public class AsteroireHandler extends Group {
    private long lastAsteroireTime; // Temps en què s'h generat la darrera gota
    private final long ASTEROIRE_TIME_INTERVAL = 1000000000; // Interval que transcorre entre gotes
    // La imatge de la gota
    private final Texture texture;
    // El so que fa quan es recull una gota amb la galleda
    private final Sound dropSound;
    // La referència a Earth per saber on dirigir les gotes
    private Earth earth;

    /**
     * El constructor genera la primera gota i guarda l'instant de temps
     */
    public AsteroireHandler(AssetManager assetManager) {
        texture = assetManager.get(AssetDescriptors.asterorieTexture);
        dropSound = assetManager.get(AssetDescriptors.asteroireSound);
        lastAsteroireTime = TimeUtils.nanoTime();
    }

    /**
     * Estableix la referència a Earth per dirigir els esterories cap allà
     */
    public void setEarth(Earth earth) {
        this.earth = earth;
        spawnAsteroire();
    }

    /**
     * Crea una asterorie si és necessari
     * @param delta
     */
    @Override
    public void act(float delta) {
        super.act(delta);
        spawnAsteroire();
    }

    /**
     * Comprova el tems transcorregut des del darrer asteroire generat i si supera l'interval estblert
     * se'n genera una altra
     */
    private void spawnAsteroire() {
        if (earth == null) return;

        if ( TimeUtils.nanoTime() - lastAsteroireTime > ASTEROIRE_TIME_INTERVAL){
            lastAsteroireTime = TimeUtils.nanoTime();
            // Calcular centre de Earth (posició + mig de la mida)
            float earthCenterX = earth.getX() + earth.getWidth() / 2;
            float earthCenterY = earth.getY() + earth.getHeight() / 2;

            Asteroire asteroire = new Asteroire(texture, earthCenterX, earthCenterY);
            // Afegim a la gota l'acció de desplaçar-se cap al centre de Earth
            // en tres segons
            asteroire.addAction(Actions.moveTo(earthCenterX - asteroire.getWidth() / 2,
                                            earthCenterY - asteroire.getHeight() / 2, 3));
            //Afegim la gota la llista d'actors del grup
            addActor(asteroire);
        }
    }

    /**
     * Comprova quants meteorits han impactat amb la Terra.
     * @param earth la Terra
     * @return quantitat de meteorits impactats
     */
    public int collectAsteroires(Earth earth) {
        int result = 0;

        // Obtenim l'iterador que ens servirà per a recórrer els actors
        Iterator<Actor> it = getChildren().iterator();

        while ( it.hasNext()) {
            // Fem el cast d'actor a asterorie
            Asteroire asteroire = (Asteroire) it.next();
            if ( asteroire.inEarth(earth) ) {
                // Si la el asteroire ha caigut a la terra eliminem la el asteroire de la llista d'actors
                removeActor(asteroire);
                result++;
                // Reproduim el so
                dropSound.play();
            }
        }
        return result;
    }

    /**
     * Elimina meteorits en col·lidir amb la lluna.
     * @return quantitat destruida
     */
    public int destroyAsteroiresWithMoon(Moon moon) {
        int destroyed = 0;
        Iterator<Actor> it = getChildren().iterator();

        while (it.hasNext()) {
            Asteroire asteroire = (Asteroire) it.next();
            Rectangle asteroidBounds = new Rectangle(asteroire.getX(), asteroire.getY(), asteroire.getWidth(), asteroire.getHeight());
            if (moon.getBounds().overlaps(asteroidBounds)) {
                removeActor(asteroire);
                destroyed++;
                dropSound.play(0.1f);
            }
        }

        return destroyed;
    }

}
