package com.exempleclasse;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;


public class Main extends Game {

    public SpriteBatch batch;
    public BitmapFont font;
    public BitmapFont titleFont;
    public FitViewport viewport;


    public void create() {
        // Recursos compartits entre pantalles
        batch = new SpriteBatch();
        viewport = new FitViewport(800, 480);

        // Font base per HUD/texto i font de titols.
        font = createFont("spaceage.ttf", 28, 2f);
        titleFont = createFont("starjout.ttf", 56, 3.2f);

        // Flux d'inici: Splash -> Menu -> Juego.
        this.setScreen(new com.exempleclasse.SplashScreen(this));
    }

    private BitmapFont createFont(String assetPath, int size, float fallbackScale) {
        // S'intenta carregar des assets; si falla s'utilitza BitmapFont per defecte.
        FileHandle[] candidates = new FileHandle[] {
            Gdx.files.internal(assetPath)
        };

        for (FileHandle fontFile : candidates) {
            if (!fontFile.exists()) {
                continue;
            }

            FreeTypeFontGenerator generator = new FreeTypeFontGenerator(fontFile);
            try {
                FreeTypeFontParameter parameter = new FreeTypeFontParameter();
                parameter.size = size;
                parameter.minFilter = TextureFilter.Linear;
                parameter.magFilter = TextureFilter.Linear;

                BitmapFont generatedFont = generator.generateFont(parameter);
                generatedFont.setUseIntegerPositions(false);
                return generatedFont;
            } finally {
                generator.dispose();
            }
        }

        BitmapFont fallback = new BitmapFont();
        fallback.setUseIntegerPositions(false);
        fallback.getData().setScale(fallbackScale);
        return fallback;
    }

    public void render() {
        super.render(); // important!
    }

    public void dispose() {
        batch.dispose();
        font.dispose();
        titleFont.dispose();
    }

}

