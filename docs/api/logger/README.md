# Logger API

`hydrogen.Logger` writes timestamped messages to the console. It has no external dependencies and does not write to files. Writes from multiple logger instances are serialized so messages and stack traces stay together.

## Create a logger

```java
Logger logger = new Logger("Game");
logger.info("Starting the game.");
```

The no-argument constructor uses the name `Hydrogen logger`. If the supplied name is `null` or blank, the same default name is used.

## Log levels

| Method | Output label | Destination | Default behavior |
| --- | --- | --- | --- |
| `info(String)` | `INFO` | Standard output | Writes the message. |
| `warning(String)` | `WARN` | Standard output | Writes the message. |
| `error(String)` | `ERROR` | Standard error | Writes the message. |
| `error(String, Throwable)` | `ERROR` | Standard error | Writes the message, then prints the cause's stack trace when the cause is not `null`. |
| `debug(String)` | `DEBUG` | Standard output | Writes only when debug is enabled. |

Each message includes the local date and time in `yyyy-MM-dd HH:mm:ss` format, the level, the logger name, and the message.

```java
logger.warning("The requested asset was not found.");

try {
    loadLevel();
} catch (Exception exception) {
    logger.error("Could not load the level.", exception);
}
```

## Configuration

Debug messages are disabled by default. Enable them with `setDebugEnabled(true)` and check the current setting with `isDebugEnabled()`.

```java
logger.setDebugEnabled(true);
logger.debug("Player position: " + player.getX() + ", " + player.getY());
```

ANSI console colors are enabled by default. Call `setColorEnabled(false)` to disable them, or `isColorEnabled()` to read the setting. The logger uses blue for info, yellow for warnings, red for errors, and cyan for debug messages.

The logger writes directly to `System.out` and `System.err`; it does not provide file output, filtering beyond debug messages, or formatting configuration.
