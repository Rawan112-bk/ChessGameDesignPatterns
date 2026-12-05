package strategy;

import java.awt.Color;

public class BlueTheme implements BoardTheme {
    @Override
    public Color getLightColor() {
        return new Color(222, 227, 230);
    }

    @Override
    public Color getDarkColor() {
        return new Color(140, 162, 173);
    }

    @Override
    public String toString() {
        return "Blue";
    }
}