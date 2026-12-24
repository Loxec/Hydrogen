package hydrogen;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static final String RESET = "\u001B[0m";
    private static final String BLUE = "\u001B[34m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";
    private static final String CYAN = "\u001B[36m";
    private static final Object OUTPUT_LOCK = new Object();

    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String name;
    private volatile boolean debugEnabled;
    private volatile boolean colorEnabled = true;

    public Logger() {
        this("Hydrogen logger");
    }

    public Logger(String name) {
        this.name = (name == null || name.trim().isEmpty()) ? "Hydrogen logger" : name;
    }

    public void info(String message) {
        log("INFO", message, null);
    }

    public void warning(String message) {
        log("WARN", message, null);
    }

    public void error(String message) {
        log("ERROR", message, null);
    }

    public void error(String message, Throwable cause) {
        log("ERROR", message, cause);
    }

    public void debug(String message) {
        if (debugEnabled) {
            log("DEBUG", message, null);
        }
    }

    public boolean isDebugEnabled() {
        return debugEnabled;
    }

    public void setDebugEnabled(boolean debugEnabled) {
        this.debugEnabled = debugEnabled;
    }

    public boolean isColorEnabled() {
        return colorEnabled;
    }

    public void setColorEnabled(boolean colorEnabled) {
        this.colorEnabled = colorEnabled;
    }

    private void log(String level, String message, Throwable cause) {
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
        String output = String.format("[%s] [%s] [%s] %s", timestamp, level, name, String.valueOf(message));
        if (colorEnabled) {
            output = getColor(level) + output + RESET;
        }

        synchronized (OUTPUT_LOCK) {
            if ("ERROR".equals(level)) {
                System.err.println(output);
                if (cause != null) {
                    cause.printStackTrace(System.err);
                }
            } else {
                System.out.println(output);
            }
        }
    }

    private String getColor(String level) {
        switch (level) {
            case "INFO":
                return BLUE;
            case "WARN":
                return YELLOW;
            case "ERROR":
                return RED;
            case "DEBUG":
                return CYAN;
            default:
                return RESET;
        }
    }
}
