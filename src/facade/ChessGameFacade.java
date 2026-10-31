package facade;

import board.Board;

public class ChessGameFacade {

    private final Board board;

    public ChessGameFacade() {
        board = Board.getInstance();
    }

    // Start a new chess game
    public void startGame() {
        board.initializeBoard();
    }

    // Restart the current chess game
    public void restartGame() {
        board.restartGame();
    }
}