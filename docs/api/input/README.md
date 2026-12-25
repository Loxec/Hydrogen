# Input API

`hydrogen.input.InputManager` records keyboard input for a `GameLoop`. A loop creates and attaches its input manager to its game panel. Retrieve that manager with `gameLoop.getInput_manager()`:

```java
InputManager input = gameLoop.getInput_manager();
```

The panel must have keyboard focus to receive key events. Input state is synchronized, so it can be queried from the game loop's update callback.

## Querying keys

| Method | Behavior |
| --- | --- |
| `isKeyDown(Key)` | Returns `true` while a key or any binding for an action is held. |
| `isKeyJustPressed(Key)` | Returns `true` after a key or action binding is pressed, until the next input update. |

`GameLoop` calls `InputManager.update()` after each update callback. This clears just-pressed state; held-key state remains until release. When the game panel loses focus, both states are cleared to prevent stuck keys.

`Key` can name a physical key such as `Key.SPACE` or a logical action such as `Key.JUMP`. Logical actions match any of their listed bindings. For example, `Key.FORWARD` accepts Z, W, or the up arrow; `Key.LEFT` accepts Q, A, or the left arrow. See `hydrogen.input.Key` for all available keys and default action bindings.

## Getting a movement direction

`getDirection(leftKey, rightKey, forwardKey, backwardKey, normalize)` combines four key states into a `Point2D.Float`. X increases to the right and Y increases downward. If both keys on an axis are held, that axis cancels to zero. With `normalize` set to `true`, diagonal input has the same vector length as input on one axis. Set it to `false` to keep the raw axis values, whose diagonal length is `sqrt(2)`.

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

When no movement key is held, the returned direction is `(0, 0)`. `getDirection` does not apply a speed or move a compound; scale the result by your game's movement speed. See [Compound movement](../compounds/README.md#position-and-movement) for an example.

## Input event methods

`InputManager` implements AWT's `KeyListener` and `FocusListener`. `keyPressed`, `keyReleased`, `focusLost`, and `update` maintain its state and are called by the game loop and Swing. Game code normally only needs `isKeyDown`, `isKeyJustPressed`, or `getDirection`; it should not call `update()` itself.
