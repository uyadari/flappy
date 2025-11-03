package io.github.example;

import com.badlogic.gdx.graphics.Texture;

public class SpriteManager {
    private java.util.HashMap<String, Texture> textures = new java.util.HashMap<>();

    public void register(String name, Texture texture) {
        textures.put(name, texture);
    }

    public Texture get(String name) {
        return textures.get(name);
    }

    public void dispose() {
        for (Texture t : textures.values()) t.dispose();
    }
}
