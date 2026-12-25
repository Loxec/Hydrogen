package hydrogen;

import hydrogen.input.InputManager;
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
    private boolean restartRequested;
    private boolean rendererFailureReported;
    private static final Logger logger = new Logger("Hydrogen GameLoop");
    private final InputManager input_manager = new InputManager();

    public GameLoop(boolean loggerDebugEnabled){
        setFocusable(true);
        addKeyListener(input_manager);
        addFocusListener(input_manager);

        logger.setDebugEnabled(loggerDebugEnabled);
        input_manager.setLoggerDebugMode(loggerDebugEnabled);
    }

    public GameLoop(boolean loggerDebugEnabled, boolean inputManagerDebugEnabled){
        setFocusable(true);
        addKeyListener(input_manager);
        addFocusListener(input_manager);

        logger.setDebugEnabled(loggerDebugEnabled);
        input_manager.setLoggerDebugMode(inputManagerDebugEnabled);
    }

    public GameLoop(){
        setFocusable(true);
        addKeyListener(input_manager);
        addFocusListener(input_manager);

        logger.setDebugEnabled(false);
        input_manager.setLoggerDebugMode(false);
    }

    public synchronized void start() {
        if (running) {
            return;
        }

        if (gameThread != null && gameThread.isAlive()) {
            restartRequested = true;
            return;
        }

        restartRequested = false;
        running = true;
        gameThread = new Thread(this::runGameLoop, "Hydrogen Game Thread");
        gameThread.setDaemon(true);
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

                input_manager.update();
                repaint();

                long frameDuration = Math.max(1L, 1_000_000_000L / preferredFPS);
                nextFrameTime += frameDuration;
                long remaining = nextFrameTime - System.nanoTime();
                if (remaining > 0) {
                    TimeUnit.NANOSECONDS.sleep(remaining);
                } else {
                    // Skip missed deadlines instead of accumulating timing drift.
                    nextFrameTime = System.nanoTime();
                }
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        } catch (RuntimeException exception) {
            logger.error("Game update failed; the game loop has stopped.", exception);
        } finally {
            boolean restart;
            synchronized (this) {
                if (gameThread == Thread.currentThread()) {
                    gameThread = null;
                    running = false;
                }
                restart = restartRequested;
                restartRequested = false;
            }
            if (restart) {
                start();
            }
        }
    }

    public synchronized void stop() {
        restartRequested = false;
        if (!running) {
            return;
        }

        running = false;
        if (gameThread != null) {
            gameThread.interrupt();
        }
        logger.info("Hydrogen Game Thread stopped.");
    }

    public void onUpdate(UpdateCallback callback) {
        this.updateCallback = callback;
    }

    public Renderer getRenderer() {
        return renderer;
    }

    public void setRenderer(Renderer renderer) {
        this.renderer = Objects.requireNonNull(renderer, "renderer");
        rendererFailureReported = false;
        repaint();
        if(logger.isDebugEnabled()) {
            logger.info("Renderer has been set.");
        }
    }

    public Renderer getDefaultRenderer() {
        return new DefaultRenderer();
    }

    public int getPreferredFPS() {
        return preferredFPS;
    }

    public InputManager getInput_manager() {
        return input_manager;
    }

    public void setPreferredFPS(int preferredFPS) {
        this.preferredFPS = Math.max(1, preferredFPS);

        if(logger.isDebugEnabled()) {
            logger.info("Preferred FPS has been set.");
        }
    }

    public boolean isRunning() {
        return running;
    }

    public void addCompound(Compound compound) {
        compounds.add(Objects.requireNonNull(compound, "compound"));

        if(logger.isDebugEnabled()) {
            logger.info("Compound has been added: " + compound);
        }
    }

    public void removeCompound(Compound compound) {
        compounds.remove(Objects.requireNonNull(compound, "compound"));

        if(logger.isDebugEnabled()) {
            logger.info("Renderer has been removed: " + compound);
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        List<Compound> snapshot = Collections.unmodifiableList(new ArrayList<>(compounds));
        try {
            renderer.render(graphics, snapshot);
            rendererFailureReported = false;
        } catch (RuntimeException exception) {
            if (!rendererFailureReported) {
                logger.error("Renderer failed while painting the game panel.", exception);
                rendererFailureReported = true;
            }
        }
    }
}
