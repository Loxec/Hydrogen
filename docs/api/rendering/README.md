# Rendering API

## `Renderer`

`hydrogen.rendering.Renderer` is the rendering interface used by `GameLoop`:

```java
void render(Graphics graphics, List<Compound> compounds);
```

The list is an immutable snapshot of the compounds present for the current paint pass. A renderer should draw that input and avoid retaining it. The `Graphics` object is owned by Swing; renderers should not dispose it. Implement this method to provide custom rendering.

## `DefaultRenderer`

`hydrogen.rendering.DefaultRenderer` draws each `Sprite` component at its local position, offset by its parent compound's position. Sprite scale is applied when calculating the image dimensions, using nearest-neighbor interpolation to keep pixel art crisp. It uses one temporary graphics context for its rendering hints and draws directly from each sprite's source image; it does not allocate a child graphics context per compound or keep a sprite registry.

`GameLoop` passes a snapshot of its compounds to the renderer. Each compound also returns an immutable snapshot of its components, so adding or removing a compound or component during an update does not mutate a collection currently being iterated by painting. A renderer's runtime exception is caught and logged by `GameLoop` so it does not escape through Swing's event dispatch thread.

## Example custom renderer

```java
public final class DebugRenderer implements Renderer {
    @Override
    public void render(Graphics graphics, List<Compound> compounds) {
        // Draw the compounds and components for this paint pass.
    }
}
```

The renderer receives compounds so it can honor their positions and inspect component types. `DefaultRenderer` currently draws `Sprite` components; custom components need a renderer that knows how to draw them.

