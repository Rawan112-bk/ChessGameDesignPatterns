package strategy;

import java.awt.Color;

public class ClassicTheme implements BoardTheme {
    @Override
    public Color getLightColor() {
        return Color.WHITE;
    }

    @Override
    public Color getDarkColor() {
        return Color.GRAY;
    }

    @Override
    public String toString() {
        return "Classic";
    }
}