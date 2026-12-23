# Rendering API

## `Renderer`

`hydrogen.rendering.Renderer` is the rendering interface used by `GameLoop`:

```java
void render(Graphics graphics);
void addSprite(Sprite sprite);
```

`render` draws the renderer's current content. `addSprite` registers a sprite with the renderer. A custom renderer can implement both methods to control how sprites are drawn.

## `DefaultRenderer`

`hydrogen.rendering.DefaultRenderer` stores sprites in a list and draws each image at the sprite's `x` and `y` position. It uses the scaled image returned by `Sprite.getSpriteImage()`.

The renderer currently has no remove or clear method and does not check for duplicate sprites. Every call to `addSprite` appends an entry.

## Current game-loop interaction

`GameLoop` inspects the components in each added `Compound` while painting and calls `addSprite` for every `Sprite` it finds. Since painting repeats and `DefaultRenderer` keeps every registration, this currently adds the same sprites repeatedly and increases the amount of work over time. This is a known limitation in the current implementation.

