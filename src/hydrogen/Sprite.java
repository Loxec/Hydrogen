package hydrogen;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Sprite {

    private final BufferedImage SpriteImage;
    private final JLabel SpriteLabel;
    private float x;
    private float y;

    public Sprite(String path,float x,float y) {

        try {
            BufferedImage Sprite = ImageIO.read(new File(path));
            JLabel SpriteL = new JLabel(new ImageIcon(Sprite));

            SpriteImage = Sprite;
            SpriteLabel = SpriteL;

            this.x = x;
            this.y = y;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public BufferedImage getSpriteBufferedImage() {
        return SpriteImage;
    }
    public Image getSpriteImage() {
        return SpriteImage.getScaledInstance(SpriteImage.getWidth(), SpriteImage.getHeight(), Image.SCALE_SMOOTH);
    }
    public JLabel getSpriteLabel() {
        return SpriteLabel;
    }

    public float getX() {
        return x;
    }
    public float getY() {
        return y;
    }

    public void setX(float x) {
        this.x = x;
    }
    public void setY(float y) {
        this.y = y;
    }

}
