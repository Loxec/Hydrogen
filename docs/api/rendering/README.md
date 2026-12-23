# Rendering API

## `Renderer`

`hydrogen.rendering.Renderer` is the rendering interface used by `GameLoop`:

```java
void render(Graphics graphics, List<Compound> compounds);
```

The list contains the compounds present for the current paint pass. A renderer should draw that input and avoid retaining it as a growing frame-to-frame collection. Implement this method to provide custom rendering.

## `DefaultRenderer`

`hydrogen.rendering.DefaultRenderer` draws each `Sprite` component at its local position, offset by its parent compound's position. Sprite scale is applied when calculating the image dimensions. The renderer does not keep a sprite registry, so repeated Swing paints do not accumulate duplicate sprites.

`GameLoop` passes a snapshot of its compounds to the renderer. Each compound also returns a snapshot of its components, so adding a compound or component during an update does not mutate a collection currently being iterated by painting.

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

