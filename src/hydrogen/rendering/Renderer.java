package hydrogen.rendering;

import hydrogen.components.Sprite;

import java.awt.*;

public interface Renderer {

    void render(Graphics g);

    void addSprite(Sprite sprite);

}