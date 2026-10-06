package hydrogen;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DefaultRenderer implements Renderer {

    List<Sprite> sprites = new ArrayList<>();

    @Override
    public void render(Graphics g) {

        Graphics2D g2 = (Graphics2D) g;

        // Sprites
        for (Sprite sprite : sprites) {
            g2.drawImage(sprite.getSpriteImage(), (int) sprite.getX(), (int) sprite.getY(),null);
        }



    }

    @Override
    public void getSprite(Sprite sprite) {
        sprites.add(sprite);
    }

}