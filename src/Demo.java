import hydrogen.Compound;
import hydrogen.GameLoop;
import hydrogen.Logger;
import hydrogen.components.Sprite;
import hydrogen.Window;

import javax.swing.SwingUtilities;

public class Demo {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Demo::startGame);
    }

    private static void startGame() {
        // First we make our window to hold our game and logger
        Window.applyRecommendedSettings();
        Window window = new Window();
        Logger logger = new Logger("Game");

        // You know some basics settings
        window.setTitle("Hydrogen");
        window.setResizable(true);

        // We create a game loop to make a playable game and then add it to the window
        GameLoop gameLoop = new GameLoop();
        window.setGameLoop(gameLoop);
        logger.info("Starting the game.");

        // Just to make everything more smooth yk
        gameLoop.setPreferredFPS(60);

        // We instantiate a new sprite from a 16 by 16 pixels image
        Sprite brickSprite = new Sprite(
                "./assets/textures/16x16_sprite.png",
                0,
                0,
                3
        );

        // Compound position is the origin; sprite coordinates are local to it.
        Compound brick = new Compound(100, 100, brickSprite);
        gameLoop.addCompound(brick);


        // The update loop, where you game work
        gameLoop.onUpdate(deltaTime -> {
            // nothing to put here for now :(
        });

        window.setVisible(true);

        gameLoop.start();
    }

}
