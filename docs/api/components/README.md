# Components and sprites

## `Component`

`hydrogen.components.Component` is a marker interface. It currently declares no methods. `Sprite` implements it, and `Compound` stores objects that implement it.

## `Sprite`

`hydrogen.components.Sprite` loads an image from a file and stores its screen position and scale.

```java
Sprite sprite = new Sprite("assets/textures/16x16_sprite.png", 100, 100);
Sprite largeSprite = new Sprite("assets/textures/16x16_sprite.png", 100, 100, 3);
```

The three-argument constructor uses scale `1`. The four-argument constructor takes an integer scale multiplier. Use a positive multiplier.

The path is passed to `new File(path)`, so a relative path is resolved from the process working directory. An unreadable file throws a `RuntimeException` wrapping the `IOException`.

### Accessors and setters

| Method | Meaning |
| --- | --- |
| `getX()` / `getY()` | Current position. |
| `setX(float)` / `setY(float)` | Change the position. |
| `getScaleMultiplier()` | Current scale factor. |
| `setScaleMultiplier(float)` | Change the scale factor. |
| `getPath()` | Original path string passed to the constructor. |
| `getSpriteBufferedImage()` | Original loaded `BufferedImage`. |
| `getSpriteImage()` | Image scaled to the current multiplier. |
| `getSpriteLabel()` | A `JLabel` containing an icon made from the loaded image. It is not added to a window automatically. |

The renderer draws the image at the sprite's own `x` and `y`. It converts those float values to integer pixel coordinates when drawing.

### Experimental overloads

The source also contains overloads that take a `Renderer` and a trailing `String path1`. The trailing string is currently unused. Prefer the constructors shown above and add sprites to the game through a `Compound` until those overloads are cleaned up.

