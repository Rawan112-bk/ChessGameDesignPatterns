package flyweight;

import javax.swing.JPanel;
import java.awt.Color;


public class HighlightStyle implements HighlightFlyweight {

    private final String name;
    private final Color color;

    public HighlightStyle(String name, Color color) {
        this.name = name;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public Color getColor() {
        return color;
    }


    @Override
    public void apply(JPanel square) {
        square.setBackground(color);
    }
}