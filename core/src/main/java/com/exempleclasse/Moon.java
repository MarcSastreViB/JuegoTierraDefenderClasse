package com.exempleclasse;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.graphics.Texture;

/**
 * La lluna orbita al voltant de la Terra i pot destruir meteorits en col·lidir.
 */
public class Moon extends Image {
    private float angleDegrees;

    public Moon(Texture texture) {
        super(texture);
        setSize(40, 40);
    }

    public void updateOrbit(float centerX, float centerY, float radius, float angularSpeedDegrees, float delta) {
        // Mantiene el angulo y calcula la posicion orbital alrededor de la Tierra.
        angleDegrees = (angleDegrees + angularSpeedDegrees * delta) % 360f;

        float moonCenterX = centerX + MathUtils.cosDeg(angleDegrees) * radius;
        float moonCenterY = centerY + MathUtils.sinDeg(angleDegrees) * radius;

        setPosition(moonCenterX - getWidth() / 2f, moonCenterY - getHeight() / 2f);
    }

    public void setAngleFromWorldPosition(float centerX, float centerY, float worldX, float worldY) {
        // Convierte el toque del usuario en angulo orbital.
        float angleRadians = MathUtils.atan2(worldY - centerY, worldX - centerX);
        angleDegrees = angleRadians * MathUtils.radiansToDegrees;
    }

    public Rectangle getBounds() {
        return new Rectangle(getX(), getY(), getWidth(), getHeight());
    }
}


