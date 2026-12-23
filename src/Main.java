import hydrogen.Compound;
import hydrogen.GameLoop;
import hydrogen.components.Sprite;
import hydrogen.Window;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::startGame);
    }

    private static void startGame() {
        // First we make our window to hold our game
        Window.applyRecommendedSettings();
        Window window = new Window();

        // You know some basics settings
        window.setTitle("Hydrogen");
        window.setResizable(true);

        // We create a game loop to make a playable game and then add it to the window
        GameLoop gameLoop = new GameLoop();
        window.setGameLoop(gameLoop);

        // Just to make everything more smooth yk
        gameLoop.setPreferredFPS(60);

        // We instantiate a new sprite from a 16 by 16 pixels image
        Sprite brickSprite = new Sprite(
                "./assets/textures/16x16_sprite.png",
                100,
                100,
                3
        );

        //Instantiating a Compound with our sprite
        Compound brick = new Compound(brickSprite.getX(), brickSprite.getY(), brickSprite);
        gameLoop.addCompound(brick);


        // Variables
        int GRAVITY = 8;

        // The update loop, where you game work
        gameLoop.onUpdate(deltaTime -> {
            // nothing to put here for now :(
        });

        window.setVisible(true);

        gameLoop.start();
    }

}
