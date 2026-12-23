# Game loop API

`hydrogen.GameLoop` is a Swing `JPanel` that runs update callbacks on a dedicated thread and asks Swing to repaint the panel.

## Basic use

```java
GameLoop gameLoop = new GameLoop();
gameLoop.setPreferredFPS(60);
gameLoop.onUpdate(deltaTime -> updateGameState(deltaTime));

window.setGameLoop(gameLoop);
window.setVisible(true);
gameLoop.start();
```

Register the callback before starting the loop. `deltaTime` is the elapsed time since the previous update, in seconds. Use it to make movement and timers independent of frame rate. The callback runs on the game thread, not the Swing event dispatch thread.

If the callback needs to update Swing widgets, queue that work on the event dispatch thread:

```java
gameLoop.onUpdate(deltaTime -> {
    SwingUtilities.invokeLater(() -> statusLabel.setText("Updated"));
});
```

Keep update work short. An uncaught exception in the callback escapes the game thread; the current loop does not recover from it automatically.

## Lifecycle and timing

| Method | Behavior |
| --- | --- |
| `start()` | Starts the game thread unless the loop is already marked as running. |
| `stop()` | Clears the running flag and interrupts the game thread. |
| `isRunning()` | Reports the running flag. |
| `onUpdate(UpdateCallback)` | Replaces the update callback. Passing `null` disables updates. |
| `setPreferredFPS(int)` | Sets the target update rate; values below 1 are clamped to 1. |
| `getPreferredFPS()` | Returns the configured target rate. |

The loop calls the update callback, requests a repaint, and waits for the next frame deadline. It uses nanosecond timing to avoid adding the full update duration to every sleep. The configured FPS remains a target; slow update work or operating-system scheduling can still lower the actual rate. If the callback throws an uncaught exception, the thread stops and the running state is reset so the loop can be started again.

## Renderer and compounds

`getRenderer()` returns the renderer used when the panel paints. `getDefaultRenderer()` creates a new `DefaultRenderer`; `setRenderer(Renderer)` replaces the active renderer. `addCompound(Compound)` stores a compound. Each paint pass gives the renderer a snapshot of the compounds; the renderer draws their components without registering them in a persistent per-frame list. See [Compounds](../compounds/README.md) and [Rendering](../rendering/README.md) for the rendering contract.

