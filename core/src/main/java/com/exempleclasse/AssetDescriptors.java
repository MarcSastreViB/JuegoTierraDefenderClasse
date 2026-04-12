package com.exempleclasse;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;


public class AssetDescriptors {

    public static final AssetDescriptor<Texture> earthTexture = new AssetDescriptor("earth.png",Texture.class);
    public static final AssetDescriptor<Texture> asteroireTexture = new AssetDescriptor("asteroire.png", Texture.class);
    public static final AssetDescriptor<Texture> moonTexture = new AssetDescriptor("moon.png", Texture.class);
    public static final AssetDescriptor<Texture> background = new AssetDescriptor("background.jpg", Texture.class);
    public static final AssetDescriptor<Music> rainMusic = new AssetDescriptor("music.mp3", Music.class);
    public static final AssetDescriptor<Sound> asteroireSound = new AssetDescriptor("asteroire.mp3", Sound.class);
}
