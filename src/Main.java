import hydrogen.GameLoop;
import hydrogen.Sprite;
import hydrogen.Window;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::startGame);
    }

    private static void startGame() {
        Window.applyRecommendedSettings();
        Window window = new Window();

        window.setTitle("Hydrogen");
        window.setResizable(true);

        GameLoop gameLoop = new GameLoop();
        window.setGameLoop(gameLoop);

        gameLoop.setPreferredFPS(60);

        // Sprite init from a 16 by 16 pixels image
        Sprite brick = new Sprite("./assets/textures/16x16_sprite.png",0,0,2);

        gameLoop.getRenderer().getSprite(brick);

        window.setVisible(true);

        gameLoop.start();
    }

}
