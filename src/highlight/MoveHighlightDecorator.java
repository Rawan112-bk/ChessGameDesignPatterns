package highlight;

import flyweight.HighlightFlyweight;

import java.awt.Point;
import java.util.Map;


public abstract class MoveHighlightDecorator implements MoveHighlighter {

    protected MoveHighlighter decoratedHighlighter;

    public MoveHighlightDecorator(MoveHighlighter decoratedHighlighter) {
        this.decoratedHighlighter = decoratedHighlighter;
    }

    @Override
    public Map<Point, HighlightFlyweight> highlight() {
        return decoratedHighlighter.highlight();
    }
}
