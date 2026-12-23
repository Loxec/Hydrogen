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
                    RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            for (Compound compound : compounds) {
                Graphics2D compoundGraphics = (Graphics2D) graphics.create();
                try {
                    compoundGraphics.translate(compound.getX(), compound.getY());
                    for (Component component : compound.getComponents()) {
                        if (component instanceof Sprite) {
                            Sprite sprite = (Sprite) component;
                            int width = Math.max(1, Math.round(sprite.getSpriteBufferedImage().getWidth()
                                    * sprite.getScaleMultiplier()));
                            int height = Math.max(1, Math.round(sprite.getSpriteBufferedImage().getHeight()
                                    * sprite.getScaleMultiplier()));
                            compoundGraphics.drawImage(sprite.getSpriteBufferedImage(),
                                    Math.round(sprite.getX()), Math.round(sprite.getY()), width, height, null);
                        }
                    }
                } finally {
                    compoundGraphics.dispose();
                }
            }
        } finally {
            graphics.dispose();
        }
    }
}
