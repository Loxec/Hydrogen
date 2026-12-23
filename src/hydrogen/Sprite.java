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
    private float scale_multiplier;

    public Sprite(String path,float x,float y) {

        try {
            BufferedImage Sprite = ImageIO.read(new File(path));
            JLabel SpriteL = new JLabel(new ImageIcon(Sprite));

            SpriteImage = Sprite;
            SpriteLabel = SpriteL;

            this.x = x;
            this.y = y;
            this.scale_multiplier = 1;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public Sprite(String path,float x,float y, int scale_multiplier) {

        try {
            BufferedImage Sprite = ImageIO.read(new File(path));
            JLabel SpriteL = new JLabel(new ImageIcon(Sprite));

            SpriteImage = Sprite;
            SpriteLabel = SpriteL;

            this.x = x;
            this.y = y;
            this.scale_multiplier = scale_multiplier;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public BufferedImage getSpriteBufferedImage() {
        return SpriteImage;
    }
    public Image getSpriteImage() {
        return SpriteImage.getScaledInstance((int) (SpriteImage.getWidth()*scale_multiplier), (int) (SpriteImage.getHeight()*scale_multiplier), Image.SCALE_SMOOTH);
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
    public float getScaleMultiplier() {return scale_multiplier;}

    public void setX(float x) {
        this.x = x;
    }
    public void setY(float y) {
        this.y = y;
    }
    public void setScaleMultiplier(float scale_multiplier) {this.scale_multiplier = scale_multiplier;}

}
