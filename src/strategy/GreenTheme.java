package strategy;

import java.awt.Color;

public class GreenTheme implements BoardTheme {
    @Override
    public Color getLightColor() {
        return new Color(238, 238, 210);
    }

    @Override
    public Color getDarkColor() {
        return new Color(118, 150, 86);
    }

    @Override
    public String toString() {
        return "Green";
    }
}