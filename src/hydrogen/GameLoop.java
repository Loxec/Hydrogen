package hydrogen;

import hydrogen.components.Component;
import hydrogen.components.Sprite;
import hydrogen.rendering.DefaultRenderer;
import hydrogen.rendering.Renderer;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

public class GameLoop extends JPanel {

    @FunctionalInterface
    public interface UpdateCallback {
        void update(double deltaTime);
    }

    private List<Compound> compounds = new ArrayList<>();
    private volatile int preferredFPS = 60;
    private volatile boolean running;
    private volatile Renderer renderer = new DefaultRenderer();
    private volatile UpdateCallback updateCallback;
    private Thread gameThread;

    public synchronized void start() {
        if (running) {
            return;
        }

        running = true;
        gameThread = new Thread(this::runGameLoop, "Hydrogen Game Thread");
        gameThread.start();
    }

    private void runGameLoop() {
        long lastTime = System.nanoTime();

        while (running) {
            long currentTime = System.nanoTime();
            double deltaTime = (currentTime - lastTime) / 1_000_000_000.0;
            lastTime = currentTime;

            UpdateCallback callback = updateCallback;
            if (callback != null) {
                callback.update(deltaTime);
            }

            repaint();

            int fps = Math.max(1, preferredFPS);
            try {
                Thread.sleep(Math.max(1, 1000 / fps));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        running = false;
    }

    public synchronized void stop() {
        running = false;
        if (gameThread != null) {
            gameThread.interrupt();
            gameThread = null;
        }
    }

    public void onUpdate(UpdateCallback callback) {
        this.updateCallback = callback;
    }

    public Renderer getRenderer() {
        return renderer;
    }

    public void setRenderer(Renderer renderer) {
        this.renderer = renderer;
        repaint();
    }

    public Renderer getDefaultRenderer() {
        return new DefaultRenderer();
    }

    public int getPreferredFPS() {
        return preferredFPS;
    }

    public void setPreferredFPS(int preferredFPS) {
        this.preferredFPS = Math.max(1, preferredFPS);
    }

    public boolean isRunning() {
        return running;
    }

    public void addCompound(Compound compound) {
        compounds.add(compound);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Renderer currentRenderer = renderer;
        List<Sprite> sprites = new ArrayList<>();
        if (currentRenderer != null) {

            for(Compound compound : compounds) {
                for(Component component : compound.getComponents()){
                    if(component instanceof Sprite){
                        sprites.add((Sprite) component);
                    }
                }
            }

            for(Sprite sprite : sprites){
                currentRenderer.addSprite(sprite);
            }
            currentRenderer.render(g);
        }
    }
}