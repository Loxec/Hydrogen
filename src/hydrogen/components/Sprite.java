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


    // Constructor
    public Sprite(String path, float x, float y) {
        this(path, x, y, 1.0f);
    }

    public Sprite(String path, float x, float y, int scaleMultiplier) {
        this(path, x, y, (float) scaleMultiplier);
    }

    public Sprite(String path, float x, float y, float scaleMultiplier) {
        this.path = Objects.requireNonNull(path, "path");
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
        int width = Math.max(1, Math.round(spriteImage.getWidth() * scaleMultiplier));
        int height = Math.max(1, Math.round(spriteImage.getHeight() * scaleMultiplier));
        return spriteImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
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
        this.x = x;
    }
    public void setY(float y) {
        this.y = y;
    }
    public void setScaleMultiplier(float scaleMultiplier) {
        if (!Float.isFinite(scaleMultiplier) || scaleMultiplier <= 0) {
            throw new IllegalArgumentException("scaleMultiplier must be a finite positive number");
        }
        this.scaleMultiplier = scaleMultiplier;
    }

}
