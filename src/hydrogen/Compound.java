package hydrogen;

import hydrogen.components.Component;

import java.util.ArrayList;
import java.util.List;

public class Compound {

    private final List<Component> components = new ArrayList<>();
    private float x;
    private float y;

    public Compound(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Compound(float x, float y, Component component) {
        this(x, y);
        components.add(component);
    }

    public List<Component> getComponents() {
        return components;
    }

    public float getX() {
        return x;
    }
    public float getY() {
        return y;
    }


    public void addComponent(Component component) {
        components.add(component);
    }

}
