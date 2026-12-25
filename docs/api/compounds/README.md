# Compound API

`hydrogen.Compound` stores a world position and a list of `Component` objects. Its position is the origin for the local coordinates of its components. Moving a compound moves all of its components together without changing their local coordinates.

## Constructors

```java
Compound player = new Compound(100, 100);
Compound brick = new Compound(100, 100, brickSprite);
```

The first constructor creates an empty compound. The second creates a compound and adds the supplied component. Both position values are floats and must be finite.

## Methods

| Method | Behavior |
| --- | --- |
| `getX()` / `getY()` | Return the current world position on one axis. |
| `setX(float)` / `setY(float)` | Set one world position coordinate. |
| `setPosition(float, float)` | Set both world position coordinates. |
| `move(float dx, float dy)` | Add the supplied offsets to the current position. |
| `getComponents()` | Returns an immutable snapshot of the component list. |
| `addComponent(Component)` / `removeComponent(Component)` | Adds or removes a component. Passing `null` throws `NullPointerException`. |

All position values and movement offsets must be finite. A non-finite value, or a move that would make the resulting position non-finite, throws `IllegalArgumentException`. The list returned by `getComponents()` cannot be modified; use the compound methods to change membership.

## Position and movement

`move(dx, dy)` is relative: `move(5, 0)` adds five to X, while `move(0, -5)` subtracts five from Y. `setPosition(x, y)` sets an absolute position. The renderer adds the compound position to each component's local position when drawing.

For keyboard movement, get a direction from the [InputManager](../input/README.md) and multiply it by the desired speed. Passing `true` for normalization keeps diagonal movement the same speed as horizontal or vertical movement:

```java
Point2D.Float direction = input.getDirection(
        Key.LEFT,
        Key.RIGHT,
        Key.FORWARD,
        Key.BACKWARD,
        true
);
player.move(direction.x * speed, direction.y * speed);
```

The direction is `(0, 0)` when no movement key is pressed, so the same update code can run every frame. This example applies `speed` units per update; multiply by `deltaTime` as well if `speed` is measured in units per second.

Add a compound to the game loop to make its components available for rendering:

```java
Sprite sprite = new Sprite("assets/textures/16x16_sprite.png", 0, 0, 3);
Compound brick = new Compound(100, 100, sprite);
gameLoop.addCompound(brick);
```

The component list uses a thread-safe collection. Position coordinates are `volatile` so updates are visible across the update and painting threads; reading X and Y separately is not an atomic two-coordinate snapshot.
