package flyweight;

import java.awt.Color;
import java.util.HashMap;

public class HighlightStyleFactory {

    private static final HashMap<String, HighlightFlyweight> styleMap = new HashMap<>();

    public static HighlightFlyweight getStyle(String name) {
        HighlightFlyweight style = styleMap.get(name);

        if (style == null) {
            style = new HighlightStyle(name, colorOf(name));
            styleMap.put(name, style);
        }
        return style;
    }


    public static int getCreatedCount() {
        return styleMap.size();
    }

    private static Color colorOf(String name) {
        switch (name) {
            case "Pawn":    return new Color(0x64B5F6); // blue
            case "Knight":  return new Color(0xFFB74D); // orange
            case "Bishop":  return new Color(0xBA68C8); // violet
            case "Rook":    return new Color(0xA1887F); // brown
            case "Queen":   return new Color(0xF48FB1); // pink
            case "King":    return new Color(0xFFF176); // yellow
            case "Capture": return new Color(0xEF5350); // red
            case "Special": return new Color(0x4DB6AC); // teal
            default:        return Color.LIGHT_GRAY;
        }
    }
}
