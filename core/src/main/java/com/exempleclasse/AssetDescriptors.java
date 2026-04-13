package com.exempleclasse;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;


public class AssetDescriptors {

    public static final AssetDescriptor<Texture> bucketTexture = new AssetDescriptor<>("earth.png", Texture.class);
    public static final AssetDescriptor<Texture> asterorieTexture = new AssetDescriptor<>("asteroire.png", Texture.class);
    public static final AssetDescriptor<Texture> moonTexture = new AssetDescriptor<>("moon.png", Texture.class);
    public static final AssetDescriptor<Texture> heartTexture = new AssetDescriptor<>("heart.png", Texture.class);
    public static final AssetDescriptor<Texture> background = new AssetDescriptor<>("background.jpg", Texture.class);
    public static final AssetDescriptor<Music> music = new AssetDescriptor<>("music.mp3", Music.class);
    public static final AssetDescriptor<Sound> asteroireSound = new AssetDescriptor<>("asteroire.mp3", Sound.class);
}
