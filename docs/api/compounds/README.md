# Compound API

`hydrogen.Compound` is a basic container for `Component` objects. It stores a position and a mutable list of components.

## Constructors

```java
Compound player = new Compound(100, 100);
Compound brick = new Compound(100, 100, brickSprite);
```

The first constructor creates an empty compound. The second creates a compound and adds the supplied component. Both position values are floats.

## Methods

| Method | Behavior |
| --- | --- |
| `getX()` / `getY()` | Return the stored compound position. |
| `getComponents()` | Returns the live mutable list of components. |
| `addComponent(Component)` | Adds a component to the list. |

There is no remove method yet. `getComponents()` exposes the internal list, so changes through that list affect the compound directly.

## Position and rendering

The compound position is currently stored as metadata. It is not automatically copied to its components or used by the renderer. Give a `Sprite` the desired screen coordinates when you construct it or change its position with `setX` and `setY`.

Add a compound to the game loop to make its sprite components available for rendering:

```java
Sprite sprite = new Sprite("assets/textures/16x16_sprite.png", 100, 100, 3);
Compound brick = new Compound(sprite.getX(), sprite.getY(), sprite);
gameLoop.addCompound(brick);
```

Build or modify compound component lists before the game starts when possible. The list is an ordinary `ArrayList` and is not synchronized for simultaneous edits from the update thread and Swing painting.

