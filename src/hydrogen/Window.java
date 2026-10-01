package hydrogen;

import javax.swing.JFrame;
import javax.swing.UIManager;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Window extends JFrame {

    private int width = 800;
    private int height = 600;

    private GameLoop gameLoop;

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
        setVisible(true);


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

            System.exit(0);
        });

    }

    private void onClose(CloseCallback callback) {
        this.closeCallback = callback;
    }

    public void applyRecommendedSettings() {

        try {

            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
            );

        } catch (Exception e) {

            e.printStackTrace();

        }

        JFrame.setDefaultLookAndFeelDecorated(true);

    }

    public GameLoop getGameLoop() {
        return gameLoop;
    }

    public void setGameLoop(GameLoop gameLoop) {
        this.gameLoop = gameLoop;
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