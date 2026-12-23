package hydrogen;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static final String RESET = "\u001B[0m";
    private static final String BLUE = "\u001B[34m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";
    private static final String CYAN = "\u001B[36m";

    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String name;
    private boolean debugEnabled;
    private boolean colorEnabled = true;

    public Logger() {
        this("Hydrogen logger");
    }

    public Logger(String name) {
        this.name = (name == null || name.isBlank()) ? "Hydrogen logger" : name;
    }

    public void info(String message) {
        log("INFO", message, false);
    }

    public void warning(String message) {
        log("WARN", message, false);
    }

    public void error(String message) {
        log("ERROR", message, true);
    }

    public void error(String message, Throwable cause) {
        error(message);
        if (cause != null) {
            cause.printStackTrace(System.err);
        }
    }

    public void debug(String message) {
        if (debugEnabled) {
            log("DEBUG", message, false);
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

    private void log(String level, String message, boolean error) {
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
        String output = String.format("[%s] [%s] [%s] %s", timestamp, level, name, message);
        String color = getColor(level);

        if (colorEnabled) {
            output = color + output + RESET;
        }

        if (error) {
            System.err.println(output);
        } else {
            System.out.println(output);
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