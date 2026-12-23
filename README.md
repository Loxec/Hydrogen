# Hydrogen

Hydrogen is an experimental 2D game engine written in Java. It uses Java Swing and AWT and currently has no external library dependencies. Its API and features are still evolving.

## Run the example

`src/Demo.java` is the current runnable example. It creates a window and game loop, loads a sprite from `assets/textures/16x16_sprite.png`, adds it to a compound, and starts the game.

Run `Main` with the project root as the working directory so the relative sprite path resolves correctly. The example uses Swing, so window setup is scheduled on Swing's event dispatch thread. Game updates run on a separate game thread.

To add update logic, put it in `gameLoop.onUpdate(...)` before `gameLoop.start()`:

```java
gameLoop.onUpdate(deltaTime -> {
    // Update game state here. deltaTime is elapsed seconds.
});
```

## API guides

Each API area has its own guide:

- [API index and startup order](docs/api/README.md)
- [Window](docs/api/window/README.md)
- [Logger](docs/api/logger/README.md)
- [Game loop](docs/api/game-loop/README.md)
- [Compounds](docs/api/compounds/README.md)
- [Components and sprites](docs/api/components/README.md)
- [Rendering](docs/api/rendering/README.md)

## Security

See the [Security Policy](SECURITY.md) for supported versions and private vulnerability reporting instructions.

## Project layout

- `src/Demo.java` — runnable example
- `src/hydrogen/` — window, game loop, and compound classes
- `src/hydrogen/components/` — component and sprite classes
- `src/hydrogen/rendering/` — renderer interface and default renderer
- `assets/` — example textures
