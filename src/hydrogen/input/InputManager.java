package hydrogen.input;

import hydrogen.Logger;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.geom.Point2D;
import java.util.HashSet;
import java.util.Set;

public class InputManager implements KeyListener, FocusListener {

    // KEY LISTENER

    private final Set<Integer> pressedKeys = new HashSet<>();
    private final Set<Integer> justPressedKeys = new HashSet<>();
    private static final Logger logger = new Logger("Hydrogen InputManager");
    private boolean loggerDebugMode = false;

    public InputManager() {
    }

    public void setLoggerDebugMode(boolean loggerDebugMode) {
        this.loggerDebugMode = loggerDebugMode;
        logger.setDebugEnabled(loggerDebugMode);
    }

    public boolean getLoggerDebugMode(){
        return this.loggerDebugMode;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public synchronized void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();

        if (pressedKeys.add(keyCode)) {
            justPressedKeys.add(keyCode);
        }

        if(logger.isDebugEnabled()) {
            logger.info("Key has been pressed: " + e.getKeyCode());
        }
    }

    @Override
    public synchronized void keyReleased(KeyEvent e) {
        pressedKeys.remove(e.getKeyCode());
    }

    public synchronized boolean isKeyDown(Key key) {
        for (int keyCode : key.getKeyCodes()) {
            if (pressedKeys.contains(keyCode)) {
                return true;
            }
        }
        return false;
    }

    public synchronized Point2D.Float getDirection(
            Key leftKey,
            Key rightKey,
            Key forwardKey,
            Key backwardKey,
            boolean normalize
    ) {
        float directionX = (isKeyDown(rightKey) ? 1 : 0) - (isKeyDown(leftKey) ? 1 : 0);
        float directionY = (isKeyDown(backwardKey) ? 1 : 0) - (isKeyDown(forwardKey) ? 1 : 0);

        if (normalize) {
            float length = (float) Math.hypot(directionX, directionY);
            if (length > 0) {
                directionX /= length;
                directionY /= length;
            }
        }

        return new Point2D.Float(directionX, directionY);
    }

    public synchronized boolean isKeyJustPressed(Key key) {
        for (int keyCode : key.getKeyCodes()) {
            if (justPressedKeys.contains(keyCode)) {
                return true;
            }
        }
        return false;
    }

    // FOCUS LISTENER

    public synchronized void update() {
        justPressedKeys.clear();

        if(logger.isDebugEnabled()) {
            logger.info("Updated");
        }
    }

    @Override
    public synchronized void focusGained(FocusEvent e) {
        if(logger.isDebugEnabled()) {
            logger.info("Focus gained.");
        }
    }

    @Override
    public synchronized void focusLost(FocusEvent e) {
        pressedKeys.clear();
        justPressedKeys.clear();

        if(logger.isDebugEnabled()) {
            logger.info("Focus lost.");
        }
    }
}
