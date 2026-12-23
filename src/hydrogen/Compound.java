package hydrogen;

import hydrogen.components.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public class Compound {

    private final List<Component> components = new CopyOnWriteArrayList<>();
    private volatile float x;
    private volatile float y;

    public Compound(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Compound(float x, float y, Component component) {
        this(x, y);
        addComponent(component);
    }

    public List<Component> getComponents() {
        return new ArrayList<>(components);
    }

    public float getX() {
        return x;
    }
    public float getY() {
        return y;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }


    public void addComponent(Component component) {
        components.add(Objects.requireNonNull(component, "component"));
    }
    public void removeComponent(Component component) {components.remove(Objects.requireNonNull(component, "component"));}
}
