package highlight;

import flyweight.HighlightFlyweight;
import flyweight.HighlightStyleFactory;

import piece.*;

import java.awt.Point;
import java.util.Map;


public class CaptureMoveDecorator extends MoveHighlightDecorator {

    private final Piece piece;
    private final Piece[][] board;

    public CaptureMoveDecorator(MoveHighlighter decoratedHighlighter, Piece piece, Piece[][] board) {
        super(decoratedHighlighter);
        this.piece = piece;
        this.board = board;
    }

    @Override
    public Map<Point, HighlightFlyweight> highlight() {
        Map<Point, HighlightFlyweight> result = decoratedHighlighter.highlight();
        for (Point p : result.keySet()) {
            boolean normalCapture = board[p.y][p.x] != null;
            boolean enPassant = piece instanceof Pawn
                    && p.x != piece.getX() && board[p.y][p.x] == null;
            if (normalCapture || enPassant) {
                result.put(p, HighlightStyleFactory.getStyle("Capture"));
            }
        }
        return result;
    }
}
