# Compound API

`hydrogen.Compound` stores a position and a list of `Component` objects. Its position is the origin for the local coordinates of its components.

## Constructors

```java
Compound player = new Compound(100, 100);
Compound brick = new Compound(100, 100, brickSprite);
```

The first constructor creates an empty compound. The second creates a compound and adds the supplied component. Both position values are floats.

## Methods

| Method | Behavior |
| --- | --- |
| `getX()` / `getY()` | Return the compound position. |
| `setX(float)` / `setY(float)` | Change the compound position. |
| `setPosition(float, float)` | Changes both position coordinates. |
| `getComponents()` | Returns an immutable snapshot of the component list. |
| `addComponent(Component)` / `removeComponent(Component)` | Adds or removes a component. Passing `null` throws `NullPointerException`. |

Coordinates must be finite numbers. The list returned by `getComponents()` cannot be modified; use the compound methods to change membership.

## Position and rendering

Component positions are local to the compound. The renderer adds the compound position when drawing each sprite. Moving the compound therefore moves all its components without changing their local coordinates.

Add a compound to the game loop to make its sprite components available for rendering:

```java
Sprite sprite = new Sprite("assets/textures/16x16_sprite.png", 0, 0, 3);
Compound brick = new Compound(100, 100, sprite);
gameLoop.addCompound(brick);
```

`GameLoop` and `Compound` use thread-safe collections for their lists. Sprite and compound position and scale values are visible across the update and painting threads. A compound owns group membership and world position; each component owns its own local state.

