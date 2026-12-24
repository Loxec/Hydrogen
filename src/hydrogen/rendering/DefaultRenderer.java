package hydrogen.rendering;

import hydrogen.components.Sprite;
import hydrogen.Compound;
import hydrogen.components.Component;

import java.awt.*;
import java.util.List;

public class DefaultRenderer implements Renderer {

    @Override
    public void render(Graphics g, List<Compound> compounds) {
        Graphics2D graphics = (Graphics2D) g.create();
        try {
            graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
            for (Compound compound : compounds) {
                float compoundX = compound.getX();
                float compoundY = compound.getY();
                for (Component component : compound.getComponents()) {
                    if (component instanceof Sprite) {
                        Sprite sprite = (Sprite) component;
                        int width = Math.max(1, Math.round(sprite.getSpriteBufferedImage().getWidth()
                                * sprite.getScaleMultiplier()));
                        int height = Math.max(1, Math.round(sprite.getSpriteBufferedImage().getHeight()
                                * sprite.getScaleMultiplier()));
                        int x = Math.round(compoundX + sprite.getX());
                        int y = Math.round(compoundY + sprite.getY());
                        graphics.drawImage(sprite.getSpriteBufferedImage(), x, y, width, height, null);
                    }
                }
            }
        } finally {
            graphics.dispose();
        }
    }
}
