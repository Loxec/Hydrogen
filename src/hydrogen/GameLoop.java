package hydrogen;

public class GameLoop {

    @FunctionalInterface
    public interface UpdateCallback {
        void update(double deltaTime);
    }

    private int preferredFPS = 60;

    private boolean running = false;

    private Renderer renderer = new DefaultRenderer();

    private UpdateCallback updateCallback;

    public void start() {

        if (running) {
            return;
        }

        running = true;

        Thread gameThread = new Thread(() -> {

            long lastTime = System.nanoTime();

            while (running) {

                long currentTime = System.nanoTime();

                double deltaTime =
                        (currentTime - lastTime) / 1_000_000_000.0;

                lastTime = currentTime;

                if (updateCallback != null) {
                    updateCallback.update(deltaTime);
                }

                if (renderer != null) {
                    renderer.render();
                }

                try {
                    Thread.sleep(1000 / preferredFPS);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }

        }, "Hydrogen Game Thread");

        gameThread.start();
    }

    public void stop() {
        running = false;
    }

    public void onUpdate(UpdateCallback callback) {
        this.updateCallback = callback;
    }

    public Renderer getRenderer() {
        return renderer;
    }

    public void setRenderer(Renderer renderer) {
        this.renderer = renderer;
    }

    public Renderer getDefaultRenderer() {
        return new DefaultRenderer();
    }

    public int getPreferredFPS() {
        return preferredFPS;
    }

    public void setPreferredFPS(int preferredFPS) {
        this.preferredFPS = preferredFPS;
    }

    public boolean isRunning() {
        return running;
    }
}