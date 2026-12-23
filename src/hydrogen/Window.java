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

    @FunctionalInterface
    private interface CloseCallback {
        void close();
    }

    private CloseCallback closeCallback;

    public Window() {

        setTitle("Window");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(width, height);
        setResizable(false);
        setLocationRelativeTo(null);

        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosed(WindowEvent e) {

                if (closeCallback != null) {
                    closeCallback.close();
                }

            }

        });

        onClose(() -> {
            if (gameLoop != null) {
                gameLoop.stop();
            }

            logger.info(getTitle() + " succesfully closed.");

            System.exit(0);
        });

    }

    private void onClose(CloseCallback callback) {
        this.closeCallback = callback;
    }

    public static void applyRecommendedSettings() {

        try {

            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
            );

        } catch (Exception e) {

            logger.error("Unable to set look and feel. Stacktrace: " + e.getStackTrace());

        }

        logger.debug("Recommended settings applied.");

        JFrame.setDefaultLookAndFeelDecorated(true);

    }

    public GameLoop getGameLoop() {
        return gameLoop;
    }

    public void setGameLoop(GameLoop gameLoop) {
        if (this.gameLoop == gameLoop) {
            return;
        }

        if (this.gameLoop != null) {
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

        this.width = width;

        setSize(this.width, this.height);

    }

    public int getWindowHeight() {
        return height;
    }

    public void setWindowHeight(int height) {

        this.height = height;

        setSize(this.width, this.height);

    }

    public void setWindowSize(int width, int height) {

        this.width = width;
        this.height = height;

        setSize(width, height);

    }

    public void centerWindow() {
        setLocationRelativeTo(null);
    }

}
