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

Register the callback before starting the loop. `deltaTime` is the elapsed time since the previous update, in seconds. Use it to make movement and timers independent of frame rate. The callback runs on the game thread, not the Swing event dispatch thread. Runtime exceptions from the callback are logged and stop the loop; call `start()` to start it again after fixing the problem.

If the callback needs to update Swing widgets, queue that work on the event dispatch thread:

```java
gameLoop.onUpdate(deltaTime -> {
    SwingUtilities.invokeLater(() -> statusLabel.setText("Updated"));
});
```

Keep update work short. A stop request does not wait for a callback that is already running to finish.

GameLoop also have an option for the debug logger, it needs to be precised at the declaration of the instance:
```java
GameLoop gameLoop = new GameLoop(true);// Logger debug option
```

This will activate the debug logger of the `GameLoop` and the `InputManager` associated with it.
You can still disable the debug logger of the `InputManager`:

```java
GameLoop gameLoop = new GameLoop(true,false);// Logger debug option + InputManager logger debug option
```

## Lifecycle and timing

| Method | Behavior |
| --- | --- |
| `start()` | Starts the game thread unless it is already running. A start requested while the previous thread is stopping is carried out after that thread exits. |
| `stop()` | Requests a stop and interrupts a sleeping game thread. It does not block for a running callback. |
| `isRunning()` | Reports the running flag. |
| `onUpdate(UpdateCallback)` | Replaces the update callback. Passing `null` disables updates. |
| `setPreferredFPS(int)` | Sets the target update rate; values below 1 are clamped to 1. |
| `getPreferredFPS()` | Returns the configured target rate. |

The loop calls the update callback, requests a repaint, and waits for the next frame deadline. It uses nanosecond timing to avoid adding the full update duration to every sleep. The configured FPS remains a target; slow update work or operating-system scheduling can still lower the actual rate. If an update callback throws a runtime exception, the error and stack trace are logged, the thread stops, and the running state is reset so the loop can be started again.

## Renderer and compounds

`getRenderer()` returns the renderer used when the panel paints. `getDefaultRenderer()` creates a new `DefaultRenderer`; `setRenderer(Renderer)` replaces the active renderer and rejects `null`. `addCompound(Compound)` and `removeCompound(Compound)` update the displayed compound set. Each paint pass gives the renderer an immutable snapshot. Runtime rendering errors are logged once until a later paint succeeds. See [Compounds](../compounds/README.md) and [Rendering](../rendering/README.md) for the rendering contract.

