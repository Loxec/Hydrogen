package hydrogen.components;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

public class Sprite implements Component {

    private final BufferedImage spriteImage;
    private final String path;
    private volatile float x;
    private volatile float y;
    private volatile float scaleMultiplier;
    private volatile ScaledImage scaledImage;

    private static final class ScaledImage {
        private final float scale;
        private final Image image;

        private ScaledImage(float scale, Image image) {
            this.scale = scale;
            this.image = image;
        }
    }

    // Constructor
    public Sprite(String path, float x, float y) {
        this(path, x, y, 1.0f);
    }

    public Sprite(String path, float x, float y, int scaleMultiplier) {
        this(path, x, y, (float) scaleMultiplier);
    }

    public Sprite(String path, float x, float y, float scaleMultiplier) {
        this.path = Objects.requireNonNull(path, "path");
        requireValidPosition(x, "x");
        requireValidPosition(y, "y");
        if (!Float.isFinite(scaleMultiplier) || scaleMultiplier <= 0) {
            throw new IllegalArgumentException("scaleMultiplier must be a finite positive number");
        }
        try {
            BufferedImage image = ImageIO.read(new File(path));
            if (image == null) {
                throw new IOException("No supported image reader found");
            }
            this.spriteImage = image;
        } catch (IOException e) {
            throw new IllegalArgumentException("Could not load sprite image: " + path, e);
        }
        this.x = x;
        this.y = y;
        this.scaleMultiplier = scaleMultiplier;
    }

    // GETTERS & SETTERS
    public BufferedImage getSpriteBufferedImage() {
        return spriteImage;
    }

    public Image getSpriteImage() {
        float currentScale = scaleMultiplier;
        ScaledImage current = scaledImage;
        if (current == null || current.scale != currentScale) {
            int width = Math.max(1, Math.round(spriteImage.getWidth() * currentScale));
            int height = Math.max(1, Math.round(spriteImage.getHeight() * currentScale));
            current = new ScaledImage(currentScale,
                    spriteImage.getScaledInstance(width, height, Image.SCALE_SMOOTH));
            scaledImage = current;
        }
        return current.image;
    }
    public float getX() {
        return x;
    }
    public float getY() {
        return y;
    }
    public float getScaleMultiplier() {return scaleMultiplier;}
    public String getPath() {return path;}

    public void setX(float x) {
        this.x = requireValidPosition(x, "x");
    }
    public void setY(float y) {
        this.y = requireValidPosition(y, "y");
    }
    public void setScaleMultiplier(float scaleMultiplier) {
        if (!Float.isFinite(scaleMultiplier) || scaleMultiplier <= 0) {
            throw new IllegalArgumentException("scaleMultiplier must be a finite positive number");
        }
        this.scaleMultiplier = scaleMultiplier;
        this.scaledImage = null;
    }

    private static float requireValidPosition(float position, String name) {
        if (!Float.isFinite(position)) {
            throw new IllegalArgumentException(name + " must be finite");
        }
        return position;
    }

}
