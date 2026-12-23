package hydrogen;

import hydrogen.rendering.DefaultRenderer;
import hydrogen.rendering.Renderer;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

public class GameLoop extends JPanel {

    @FunctionalInterface
    public interface UpdateCallback {
        void update(double deltaTime);
    }

    private final List<Compound> compounds = new CopyOnWriteArrayList<>();
    private volatile int preferredFPS = 60;
    private volatile boolean running;
    private volatile Renderer renderer = new DefaultRenderer();
    private volatile UpdateCallback updateCallback;
    private Thread gameThread;
    private static final Logger logger = new Logger("Hydrogen GameLoop");

    public synchronized void start() {
        if (gameThread != null && gameThread.isAlive()) {
            return;
        }

        running = true;
        gameThread = new Thread(this::runGameLoop, "Hydrogen Game Thread");
        gameThread.start();
        logger.info("Hydrogen Game Thread started.");
    }

    private void runGameLoop() {
        long previousTime = System.nanoTime();
        long nextFrameTime = previousTime;

        try {
            while (running) {
                long currentTime = System.nanoTime();
                double deltaTime = (currentTime - previousTime) / 1_000_000_000.0;
                previousTime = currentTime;

                UpdateCallback callback = updateCallback;
                if (callback != null) {
                    callback.update(deltaTime);
                }

                repaint();

                long frameDuration = Math.max(1L, 1_000_000_000L / Math.max(1, preferredFPS));
                nextFrameTime += frameDuration;
                long remaining = nextFrameTime - System.nanoTime();
                if (remaining > 0) {
                    TimeUnit.NANOSECONDS.sleep(remaining);
                } else {
                    // Skip missed deadlines instead of accumulating timing drift.
                    nextFrameTime = System.nanoTime();
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            synchronized (this) {
                if (gameThread == Thread.currentThread()) {
                    running = false;
                    gameThread = null;
                }
            }
        }
    }

    public synchronized void stop() {
        running = false;
        if (gameThread != null) {
            gameThread.interrupt();
            logger.info("Hydrogen Game Thread stopped.");
        }
    }

    public void onUpdate(UpdateCallback callback) {
        this.updateCallback = callback;
    }

    public Renderer getRenderer() {
        return renderer;
    }

    public void setRenderer(Renderer renderer) {
        this.renderer = Objects.requireNonNull(renderer, "renderer");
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
        compounds.add(Objects.requireNonNull(compound, "compound"));
    }

    public void removeCompound(Compound compound) {
        compounds.remove(Objects.requireNonNull(compound, "compound"));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Renderer currentRenderer = renderer;
        if (currentRenderer != null) {
            currentRenderer.render(g, Collections.unmodifiableList(new ArrayList<>(compounds)));
        }
    }
}
