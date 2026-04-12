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
 * Gestiona les gotes que van apareixent, caient i desapareixent. És un grup d'actors que
 * contindrà les gotes com a actors
 */
public class DropletHandler extends Group {
    private long lastDropletTime; // Temps en què s'h generat la darrera gota
    private final long DROPLET_TIME_INTERVAL = 1000000000; // Interval que transcorre entre gotes
    // La imatge de la gota
    private final Texture texture;
    // El so que fa quan es recull una gota amb la galleda
    private final Sound dropSound;
    // La referència a Earth per saber on dirigir les gotes
    private Earth earth;

    /**
     * El constructor genera la primera gota i guarda l'instant de temps
     */
    public DropletHandler(AssetManager assetManager) {
        texture = assetManager.get(AssetDescriptors.asteroireTexture);
        dropSound = assetManager.get(AssetDescriptors.asteroireSound);
        lastDropletTime = TimeUtils.nanoTime();
    }

    /**
     * Estableix la referència a Earth per dirigir les gotes cap allà
     */
    public void setEarth(Earth earth) {
        this.earth = earth;
        spawnDroplet();
    }

    /**
     * Crea una gota si és necessari
     * @param delta
     */
    @Override
    public void act(float delta) {
        super.act(delta);
        spawnDroplet();
    }

    /**
     * Comprova el tems transcorregut des de la darrera gota generada i si supera l'interval estblert
     * se'n genera una altra
     */
    private void spawnDroplet() {
        if (earth == null) return;

        if ( TimeUtils.nanoTime() - lastDropletTime > DROPLET_TIME_INTERVAL ){
            lastDropletTime = TimeUtils.nanoTime();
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
     * Comprova si alguna de les gotes ha caigut a la galleda
     * @param earth la galleda
     * @return cert si alguna gota ha caigut a la galleda
     */
    public boolean collectDroplet(Earth earth) {
        boolean result = false;

        // Obtenim l'iterador que ens servirà per a recórrer els actors
        Iterator<Actor> it = getChildren().iterator();

        while ( it.hasNext()) {
            // Fem el cast d'actor a gota
            Asteroire asteroire = (Asteroire) it.next();
            if ( asteroire.inBucket(earth) ) {
                // Si la gota ha caigut a la galleda eliminem la gota de la llista d'actors
                removeActor(asteroire);
                result = true;
                // Reproduim el so
                dropSound.play();
            }
        }
        return result;
    }

    /**
     * Elimina els meteorits que col·lisionen amb la lluna.
     */
    public void destroyDropletWithMoon(Moon moon) {
        Iterator<Actor> it = getChildren().iterator();

        while (it.hasNext()) {
            Asteroire asteroire = (Asteroire) it.next();
            Rectangle asteroidBounds = new Rectangle(asteroire.getX(), asteroire.getY(), asteroire.getWidth(), asteroire.getHeight());
            if (moon.getBounds().overlaps(asteroidBounds)) {
                removeActor(asteroire);
            }
        }
    }

}
