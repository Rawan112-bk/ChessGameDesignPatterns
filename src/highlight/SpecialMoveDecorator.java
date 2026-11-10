package highlight;

import flyweight.HighlightFlyweight;
import flyweight.HighlightStyleFactory;

import piece.*;

import java.awt.Point;
import java.util.Map;


public class SpecialMoveDecorator extends MoveHighlightDecorator {

    private final Piece piece;

    public SpecialMoveDecorator(MoveHighlighter decoratedHighlighter, Piece piece) {
        super(decoratedHighlighter);
        this.piece = piece;
    }

    @Override
    public Map<Point, HighlightFlyweight> highlight() {
        Map<Point, HighlightFlyweight> result = decoratedHighlighter.highlight();
        for (Point p : result.keySet()) {
            boolean castling = piece instanceof King
                    && Math.abs(p.x - piece.getX()) == 2;
            boolean doubleStep = piece instanceof Pawn
                    && Math.abs(p.y - piece.getY()) == 2;
            if (castling || doubleStep) {
                result.put(p, HighlightStyleFactory.getStyle("Special"));
            }
        }
        return result;
    }
}
