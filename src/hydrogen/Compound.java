package hydrogen;

import hydrogen.components.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public class Compound {

    private final List<Component> components = new CopyOnWriteArrayList<>();
    private volatile float x;
    private volatile float y;

    public Compound(float x, float y) {
        setPosition(x, y);
    }

    public Compound(float x, float y, Component component) {
        this(x, y);
        addComponent(component);
    }

    public List<Component> getComponents() {
        return Collections.unmodifiableList(new ArrayList<>(components));
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public void setX(float x) {
        this.x = requireFinite(x, "x");
    }

    public void setY(float y) {
        this.y = requireFinite(y, "y");
    }

    public void move(float dx, float dy) {
        this.x = requireFinite(x + dx, "x");
        this.y = requireFinite(y + dy, "y");
    }

    public void setPosition(float x, float y) {
        float validX = requireFinite(x, "x");
        float validY = requireFinite(y, "y");
        this.x = validX;
        this.y = validY;
    }

    public void addComponent(Component component) {
        components.add(Objects.requireNonNull(component, "component"));
    }

    public void removeComponent(Component component) {
        components.remove(Objects.requireNonNull(component, "component"));
    }

    private static float requireFinite(float value, String name) {
        if (!Float.isFinite(value)) {
            throw new IllegalArgumentException(name + " must be finite");
        }
        return value;
    }
}
