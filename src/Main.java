import hydrogen.GameLoop;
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

        gameLoop.onUpdate(deltaTime -> {

            System.out.println(deltaTime);

        });

        gameLoop.setRenderer(gameLoop.getDefaultRenderer());

        gameLoop.start();
    }

}