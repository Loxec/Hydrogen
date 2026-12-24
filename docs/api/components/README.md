# Components and sprites

## `Component`

`hydrogen.components.Component` is a marker interface. It currently declares no methods. `Sprite` implements it, and `Compound` stores objects that implement it. Components own their local state; a compound supplies grouping and world position, and a renderer supplies drawing behavior.

## `Sprite`

`hydrogen.components.Sprite` loads an image from a file and stores its local position and scale.

```java
Sprite sprite = new Sprite("assets/textures/16x16_sprite.png", 100, 100);
Sprite largeSprite = new Sprite("assets/textures/16x16_sprite.png", 100, 100, 3);
```

The three-argument constructor uses scale `1`. The four-argument constructor accepts a positive integer scale multiplier; a float overload is also available for fractional scaling. The multiplier must be finite and greater than zero.

The path is passed to `new File(path)`, so a relative path is resolved from the process working directory. A missing, unreadable, or unsupported image throws an `IllegalArgumentException` with the original `IOException` as its cause. Position values must be finite and scale must be finite and greater than zero.

### Accessors and setters

| Method | Meaning |
| --- | --- |
| `getX()` / `getY()` | Current position. |
| `setX(float)` / `setY(float)` | Change the position. |
| `getScaleMultiplier()` | Current scale factor. |
| `setScaleMultiplier(float)` | Change the scale factor. |
| `getPath()` | Original path string passed to the constructor. |
| `getSpriteBufferedImage()` | Original loaded `BufferedImage`. |
| `getSpriteImage()` | Image scaled to the current multiplier, cached until the multiplier changes. |

Sprite coordinates are local to the parent compound. The renderer adds the compound position to these coordinates and converts the result to integer pixel coordinates. Sprite loads the image directly; it does not create Swing child widgets or register itself with a renderer.

The experimental constructors that accepted a renderer and an unused extra path have been removed. Add sprites to compounds and let `GameLoop` pass those compounds to the renderer each paint pass.

