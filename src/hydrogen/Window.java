package hydrogen;

import javax.swing.JFrame;
import javax.swing.UIManager;
import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Window extends JFrame {

    private int width = 800;
    private int height = 600;
    private GameLoop gameLoop;

    private static final Logger logger = new Logger("Hydrogen Window");

    public Window() {
        setTitle("Window");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(width, height);
        setResizable(false);
        setLocationRelativeTo(null);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent event) {
                if (gameLoop != null) {
                    gameLoop.stop();
                }
                logger.info(getTitle() + " successfully closed.");
            }
        });
    }

    public static void applyRecommendedSettings() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            JFrame.setDefaultLookAndFeelDecorated(true);
            logger.debug("Recommended settings applied.");
        } catch (Exception exception) {
            logger.error("Unable to apply recommended look and feel settings.", exception);
        }
    }

    public GameLoop getGameLoop() {
        return gameLoop;
    }

    public void setGameLoop(GameLoop gameLoop) {
        if (this.gameLoop == gameLoop) {
            return;
        }

        if (this.gameLoop != null) {
            this.gameLoop.stop();
            getContentPane().remove(this.gameLoop);
        }

        this.gameLoop = gameLoop;
        if (gameLoop != null) {
            getContentPane().add(gameLoop, BorderLayout.CENTER);
        }

        revalidate();
        repaint();
        logger.info("A game loop has been applied to " + getTitle() + ".");
    }

    public int getWindowWidth() {
        return width;
    }

    public void setWindowWidth(int width) {
        this.width = requirePositiveDimension(width, "width");
        setSize(this.width, this.height);
    }

    public int getWindowHeight() {
        return height;
    }

    public void setWindowHeight(int height) {
        this.height = requirePositiveDimension(height, "height");
        setSize(this.width, this.height);
    }

    public void setWindowSize(int width, int height) {
        this.width = requirePositiveDimension(width, "width");
        this.height = requirePositiveDimension(height, "height");
        setSize(this.width, this.height);
    }

    private static int requirePositiveDimension(int dimension, String name) {
        if (dimension <= 0) {
            throw new IllegalArgumentException(name + " must be greater than zero");
        }
        return dimension;
    }

    public void centerWindow() {
        setLocationRelativeTo(null);
    }
}
