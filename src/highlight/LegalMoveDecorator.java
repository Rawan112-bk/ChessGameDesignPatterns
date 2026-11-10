package highlight;

import flyweight.HighlightFlyweight;

import java.awt.Point;
import java.util.Map;
import java.util.function.Predicate;


public class LegalMoveDecorator extends MoveHighlightDecorator {

    private final Predicate<Point> isLegal;

    public LegalMoveDecorator(MoveHighlighter decoratedHighlighter, Predicate<Point> isLegal) {
        super(decoratedHighlighter);
        this.isLegal = isLegal;
    }

    @Override
    public Map<Point, HighlightFlyweight> highlight() {
        Map<Point, HighlightFlyweight> result = decoratedHighlighter.highlight();
        result.keySet().removeIf(p -> !isLegal.test(p));
        return result;
    }
}
