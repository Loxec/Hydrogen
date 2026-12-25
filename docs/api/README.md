# Hydrogen API

This index describes the public classes currently under `src/hydrogen`. Hydrogen is an early project, so the API may change as the engine develops.

## Guides

- [Window](window/README.md): create and configure the Swing window.
- [Logger](logger/README.md): write timestamped console messages.
- [Game loop](game-loop/README.md): updates, timing, start and stop, and compounds.
- [Input](input/README.md): keyboard state and movement direction helpers.
- [Compounds](compounds/README.md): group components and store a position.
- [Components and sprites](components/README.md): the component marker and image sprites.
- [Rendering](rendering/README.md): renderer interfaces and the built-in renderer.

## Startup order

`Demo.java` is the runnable example. Its setup follows this order:

1. Run Swing setup on the event dispatch thread.
2. Call `Window.applyRecommendedSettings()` before constructing a window.
3. Create a `Window` and a `GameLoop`, then attach the loop with `window.setGameLoop(...)`.
4. Create sprites and compounds, and add compounds with `gameLoop.addCompound(...)`.
5. Register update logic with `gameLoop.onUpdate(...)`.
6. Show the window and call `gameLoop.start()`.

The update callback runs on Hydrogen's game thread. Swing window and widget changes belong on the Swing event dispatch thread. `deltaTime` is measured in seconds.

## Coordinate and asset notes

Sprite positions are local coordinates in pixels. The renderer adds each parent `Compound`'s position when drawing the sprite, so moving a compound moves all its sprite components together.

`Sprite` loads an image from a filesystem path. Relative paths are resolved from the process working directory. The example expects the working directory to be the project root, where `assets/textures/16x16_sprite.png` is located.

