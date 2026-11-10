package highlight;

import flyweight.HighlightFlyweight;
import flyweight.HighlightStyleFactory;

import piece.*;

import java.awt.Point;
import java.util.LinkedHashMap;
import java.util.Map;

public class BasicMoveHighlighter implements MoveHighlighter {

    private final Piece piece;
    private final Piece[][] board;

    public BasicMoveHighlighter(Piece piece, Piece[][] board) {
        this.piece = piece;
        this.board = board;
    }

    @Override
    public Map<Point, HighlightFlyweight> highlight() {
        Map<Point, HighlightFlyweight> result = new LinkedHashMap<>();
        HighlightFlyweight style = HighlightStyleFactory.getStyle(nameOf(piece));
        for (Point p : piece.getPossibleMoves(board)) {
            result.put(p, style);
        }
        return result;
    }

    private static String nameOf(Piece piece) {
        if (piece instanceof Pawn)   return "Pawn";
        if (piece instanceof Knight) return "Knight";
        if (piece instanceof Bishop) return "Bishop";
        if (piece instanceof Rook)   return "Rook";
        if (piece instanceof Queen)  return "Queen";
        return "King";
    }
}
