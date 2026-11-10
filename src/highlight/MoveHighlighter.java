package highlight;

import flyweight.HighlightFlyweight;

import java.awt.Point;
import java.util.Map;


public interface MoveHighlighter {

    Map<Point, HighlightFlyweight> highlight();
}
