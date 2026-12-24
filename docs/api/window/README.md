# Window API

`hydrogen.Window` extends `JFrame` and hosts a `GameLoop` panel.

## Create and show a window

Construct and configure Swing objects on the Swing event dispatch thread. The constructor creates an 800 by 600 pixel window, sets the initial title to `Window`, and leaves it hidden. Call `setVisible(true)` after attaching the game loop and setting the window options.

```java
SwingUtilities.invokeLater(() -> {
    Window.applyRecommendedSettings();

    Window window = new Window();
    window.setTitle("Hydrogen");
    window.setResizable(true);

    GameLoop gameLoop = new GameLoop();
    window.setGameLoop(gameLoop);

    window.setVisible(true);
    gameLoop.start();
});
```

Call `applyRecommendedSettings()` before constructing the first window. It selects the operating system look and feel and enables the default decorated frame style. If Swing cannot apply the look and feel, the exception and stack trace are logged and construction continues.

## Methods

| Method | Behavior |
| --- | --- |
| `setGameLoop(GameLoop)` | Adds the panel to the center of the window. Stops and replaces an existing game loop; passing `null` stops and removes it. |
| `getGameLoop()` | Returns the attached game loop, or `null` if none is attached. |
| `getWindowWidth()` / `getWindowHeight()` | Return the stored window dimensions. |
| `setWindowWidth(int)` / `setWindowHeight(int)` | Change one stored dimension and resize the frame. |
| `setWindowSize(int, int)` | Change both stored dimensions and resize the frame. |
| `centerWindow()` | Centers the frame on the screen. |

Inherited `JFrame` methods such as `setTitle`, `setResizable`, and `setVisible` are also available. The size values are frame dimensions in pixels, including window decorations.

## Closing behavior

The window uses `DISPOSE_ON_CLOSE`. Closing it stops the attached game loop and disposes that window without calling `System.exit`. Window dimensions must be positive integers.

