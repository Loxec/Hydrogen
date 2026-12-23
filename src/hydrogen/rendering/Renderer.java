package hydrogen.rendering;

import hydrogen.Compound;

import java.awt.*;
import java.util.List;

public interface Renderer {

    void render(Graphics g, List<Compound> compounds);

}
