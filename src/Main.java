import hydrogen.GameLoop;
import hydrogen.Sprite;
import hydrogen.Window;

public class Main {

    public static void main(String[] args) {

        Window window = new Window();
        window.applyRecommendedSettings();

        window.setTitle("Hydrogen testings");
        window.setResizable(true);

        GameLoop gameLoop = new GameLoop();

        window.setGameLoop(gameLoop);

        gameLoop.setPreferredFPS(60);

        // Sprite init
        Sprite brick = new Sprite("C:\\Users\\lily\\Desktop\\cobblestone_bricks.png",50,50);


        gameLoop.getRenderer().getSprite(brick);

        gameLoop.onUpdate(deltaTime -> {

        });

        gameLoop.setRenderer(gameLoop.getDefaultRenderer());

        gameLoop.start();
    }

}