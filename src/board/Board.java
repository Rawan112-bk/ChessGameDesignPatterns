package board;

import piece.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;


import factory.PieceCreator;
import factory.RookCreator;
import factory.KnightCreator;
import factory.BishopCreator;
import factory.QueenCreator;
import factory.KingCreator;
import factory.PawnCreator;
import piece.Piece;


import highlight.MoveHighlighter;
import flyweight.HighlightFlyweight;
import highlight.BasicMoveHighlighter;
import highlight.SpecialMoveDecorator;
import highlight.CaptureMoveDecorator;
import highlight.LegalMoveDecorator;
import java.util.ArrayList;
import java.util.Map;

// Observer pattern
import observer.Subject;
import observer.TurnObserver;
import observer.StatusObserver;

// Strategy pattern
import strategy.BoardTheme;
import strategy.ClassicTheme;
import strategy.GreenTheme;
import strategy.BlueTheme;



public class Board {
    private Piece[][] board;
    private JPanel[][] squares;
    private JFrame window;
    private JLabel selectedPieceLabel;
    private Point selectedPiecePosition;
    private String currentTurn;
    private JLabel turnLabel;
    private JLabel statusLabel;
    private Subject subject;                          // Observer: the Subject
    private BoardTheme theme = new ClassicTheme();    // Strategy: the Context holds a strategy
    private JButton restartButton;
    private final List<Point> highlighted = new ArrayList<>();
    private int moveCount;  // Track move number for en passant
    
    private static Board instance;
    
    private Board() {
    board = new Piece[8][8];
    squares = new JPanel[8][8];
    currentTurn = "white";
    moveCount = 0;
}

public static synchronized Board getInstance() {
    if (instance == null) {
        instance = new Board();
    }
    return instance;
}






public void restartGame() {

    // Close the current game window
    if (window != null) {
        window.dispose();
    }
    highlighted.clear();

    // Reset the board
    board = new Piece[8][8];
    squares = new JPanel[8][8];

    // Reset selected piece
    selectedPieceLabel = null;
    selectedPiecePosition = null;

    // Reset game information
    currentTurn = "white";
    moveCount = 0;

    // Start a new game
    initializeBoard();
}

    // make this method public so King can use it
    public boolean isSquareUnderAttack(int x, int y, String kingColor) {
        String opponentColor = kingColor.equals("white") ? "black" : "white";

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = board[row][col];
                if (piece != null && piece.getColor().equals(opponentColor)) {
                    // For pawns, check diagonal attacks only (not forward moves)
                    if (piece instanceof Pawn) {
                        int direction = opponentColor.equals("white") ? -1 : 1;
                        if (Math.abs(x - col) == 1 && y == row + direction) {
                            return true;
                        }
                    } else if (piece.isValidMove(x, y, board)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void initializeBoard() {
        window = new JFrame("Simple Chess");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(750, 850);
        window.setLayout(new BorderLayout());

      JPanel topPanel = new JPanel(new GridLayout(4, 1));
        topPanel.setBackground(Color.LIGHT_GRAY);
       

        turnLabel = new JLabel("White's Turn", SwingConstants.CENTER);
        turnLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(turnLabel);

        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));
        statusLabel.setForeground(Color.RED);
        topPanel.add(statusLabel);

        // Observer: create the Subject and attach the observers
        subject = new Subject();
        new TurnObserver(subject, turnLabel);
        new StatusObserver(subject, statusLabel);
        
        restartButton = new JButton("Restart Game");
restartButton.setFont(new Font("Arial", Font.BOLD, 16));

restartButton.addActionListener(e -> {
    int choice = JOptionPane.showConfirmDialog(
            window,
            "Are you sure you want to restart the game?",
            "Restart Game",
            JOptionPane.YES_NO_OPTION
    );

    if (choice == JOptionPane.YES_OPTION) {
        restartGame();
    }
});


topPanel.add(restartButton);

             // Strategy: choose the board theme at run time
        BoardTheme[] themes = { new ClassicTheme(), new GreenTheme(), new BlueTheme() };
        JComboBox<BoardTheme> themeBox = new JComboBox<BoardTheme>(themes);
        for (BoardTheme t : themes) {
            if (t.getClass() == theme.getClass()) themeBox.setSelectedItem(t);
        }
        themeBox.addActionListener(e -> setTheme((BoardTheme) themeBox.getSelectedItem()));
        topPanel.add(themeBox);

        window.add(topPanel, BorderLayout.NORTH);

        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(8, 8));

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                JPanel square = new JPanel();
                square.setLayout(new BorderLayout());

                if ((row + col) % 2 == 0) {
                    square.setBackground(theme.getLightColor());
                } else {
                    square.setBackground(theme.getDarkColor());
                }

                squares[row][col] = square;
                addSquareClickListener(square, row, col);
                boardPanel.add(square);
            }
        }

        window.add(boardPanel, BorderLayout.CENTER);
        window.setLocationRelativeTo(null);

        setupPieces();
        window.setVisible(true);
    }

    
private void setupPieces() {

    // Create the Factory Method creators
    PieceCreator rookCreator = new RookCreator();
    PieceCreator knightCreator = new KnightCreator();
    PieceCreator bishopCreator = new BishopCreator();
    PieceCreator queenCreator = new QueenCreator();
    PieceCreator kingCreator = new KingCreator();
    PieceCreator pawnCreator = new PawnCreator();

    // BLACK pieces
    board[0][0] = rookCreator.createPiece(0, 0, "black");
    addPieceToSquare(squares[0][0], board[0][0], "♜");

    board[0][1] = knightCreator.createPiece(1, 0, "black");
    addPieceToSquare(squares[0][1], board[0][1], "♞");

    board[0][2] = bishopCreator.createPiece(2, 0, "black");
    addPieceToSquare(squares[0][2], board[0][2], "♝");

    board[0][3] = queenCreator.createPiece(3, 0, "black");
    addPieceToSquare(squares[0][3], board[0][3], "♛");

    board[0][4] = kingCreator.createPiece(4, 0, "black");
    addPieceToSquare(squares[0][4], board[0][4], "♚");

    board[0][5] = bishopCreator.createPiece(5, 0, "black");
    addPieceToSquare(squares[0][5], board[0][5], "♝");

    board[0][6] = knightCreator.createPiece(6, 0, "black");
    addPieceToSquare(squares[0][6], board[0][6], "♞");

    board[0][7] = rookCreator.createPiece(7, 0, "black");
    addPieceToSquare(squares[0][7], board[0][7], "♜");

    // BLACK pawns
    for (int col = 0; col < 8; col++) {
        Piece blackPawn =
                pawnCreator.createPiece(col, 1, "black");

        board[1][col] = blackPawn;
        addPieceToSquare(squares[1][col], blackPawn, "♟");
    }

    // WHITE pawns
    for (int col = 0; col < 8; col++) {
        Piece whitePawn =
                pawnCreator.createPiece(col, 6, "white");

        board[6][col] = whitePawn;
        addPieceToSquare(squares[6][col], whitePawn, "♙");
    }

    // WHITE pieces
    board[7][0] = rookCreator.createPiece(0, 7, "white");
    addPieceToSquare(squares[7][0], board[7][0], "♖");

    board[7][1] = knightCreator.createPiece(1, 7, "white");
    addPieceToSquare(squares[7][1], board[7][1], "♘");

    board[7][2] = bishopCreator.createPiece(2, 7, "white");
    addPieceToSquare(squares[7][2], board[7][2], "♗");

    board[7][3] = queenCreator.createPiece(3, 7, "white");
    addPieceToSquare(squares[7][3], board[7][3], "♕");

    board[7][4] = kingCreator.createPiece(4, 7, "white");
    addPieceToSquare(squares[7][4], board[7][4], "♔");

    board[7][5] = bishopCreator.createPiece(5, 7, "white");
    addPieceToSquare(squares[7][5], board[7][5], "♗");

    board[7][6] = knightCreator.createPiece(6, 7, "white");
    addPieceToSquare(squares[7][6], board[7][6], "♘");

    board[7][7] = rookCreator.createPiece(7, 7, "white");
    addPieceToSquare(squares[7][7], board[7][7], "♖");
}



    private void addPieceToSquare(JPanel square, Piece piece, String symbol) {
        JLabel pieceLabel = new JLabel(symbol, SwingConstants.CENTER);
        pieceLabel.setFont(new Font("Serif", Font.PLAIN, 60));
        pieceLabel.putClientProperty("piece", piece);
        square.add(pieceLabel, BorderLayout.CENTER);
    }

    private void addSquareClickListener(JPanel square, int row, int col) {
        square.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleSquareClick(square, row, col);
            }
        });
    }

    private Point findKing(String color) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = board[row][col];
                if (piece instanceof King && piece.getColor().equals(color)) {
                    return new Point(col, row);
                }
            }
        }
        return null;
    }

    private boolean isInCheck(String color) {
        Point kingPos = findKing(color);
        if (kingPos == null) return false;

        return isSquareUnderAttack(kingPos.x, kingPos.y, color);
    }

    private boolean wouldBeInCheck(int fromX, int fromY, int toX, int toY, String color) {
        Piece movingPiece = board[fromY][fromX];
        Piece capturedPiece = board[toY][toX];
        int oldX = movingPiece.getX();
        int oldY = movingPiece.getY();

        board[toY][toX] = movingPiece;
        board[fromY][fromX] = null;
        movingPiece.setX(toX);
        movingPiece.setY(toY);

        boolean inCheck = isInCheck(color);

        board[fromY][fromX] = movingPiece;
        board[toY][toX] = capturedPiece;
        movingPiece.setX(oldX);
        movingPiece.setY(oldY);

        return inCheck;
    }

    private boolean hasLegalMoves(String color) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = board[row][col];
                if (piece != null && piece.getColor().equals(color)) {
                    List<Point> possibleMoves = piece.getPossibleMoves(board);
                    for (Point move : possibleMoves) {
                        if (!wouldBeInCheck(col, row, move.x, move.y, color)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private void checkGameState() {
        boolean inCheck = isInCheck(currentTurn);
        boolean hasLegalMoves = hasLegalMoves(currentTurn);

        if (!hasLegalMoves) {
            if (inCheck) {
                String winner = currentTurn.equals("white") ? "Black" : "White";
                subject.setStatus("CHECKMATE! " + winner + " wins!");
                disableBoard();
                JOptionPane.showMessageDialog(window,
                        winner + " wins by checkmate!",
                        "Game Over",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                subject.setStatus("STALEMATE! It's a draw!");
                disableBoard();
                JOptionPane.showMessageDialog(window,
                        "The game is a draw by stalemate!",
                        "Game Over",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } else if (inCheck) {
            subject.setStatus("CHECK!");
        } else {
            subject.setStatus("");
        }
    }

    private void disableBoard() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                for (MouseListener ml : squares[row][col].getMouseListeners()) {
                    squares[row][col].removeMouseListener(ml);
                }
            }
        }
    }

    private void handleSquareClick(JPanel clickedSquare, int row, int col) {
        if (selectedPieceLabel == null) {
            Component[] components = clickedSquare.getComponents();
            if (components.length > 0 && components[0] instanceof JLabel label) {
                Piece piece = (Piece) label.getClientProperty("piece");

                if (piece != null && piece.getColor().equals(currentTurn)) {
                    selectedPieceLabel = label;
                    selectedPiecePosition = new Point(col, row);
                    clickedSquare.setBorder(BorderFactory.createLineBorder(Color.YELLOW, 3));
                    showHighlights(piece);
                } else {
                    showInvalidTurnMessage();
                }
            }
        } else {
            clearHighlights();
            int fromRow = selectedPiecePosition.y;
            int fromCol = selectedPiecePosition.x;

            Piece movingPiece = board[fromRow][fromCol];

            if (movingPiece != null && movingPiece.isValidMove(col, row, board)) {
                // Special check for castling - king cannot move through check
                if (movingPiece instanceof King king && Math.abs(col - fromCol) == 2) {
                    if (!king.isCastlingPathSafe(col, board, this)) {
                        squares[fromRow][fromCol].setBorder(null);
                        selectedPieceLabel = null;
                        selectedPiecePosition = null;
                        JOptionPane.showMessageDialog(window,
                                "Cannot castle through check!",
                                "Illegal Move",
                                JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                }

                if (wouldBeInCheck(fromCol, fromRow, col, row, currentTurn)) {
                    squares[fromRow][fromCol].setBorder(null);
                    selectedPieceLabel = null;
                    selectedPiecePosition = null;
                    JOptionPane.showMessageDialog(window,
                            "This move would leave your king in check!",
                            "Illegal Move",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                
                
                
performValidatedMove(
        fromCol, fromRow, col, row
);




            } else {
                squares[fromRow][fromCol].setBorder(null);
            }

            selectedPieceLabel = null;
            selectedPiecePosition = null;
        }
    }
    

// ---------- Decorator: colour the moves of the selected piece ----------
private void showHighlights(Piece piece) {
    clearHighlights();

    MoveHighlighter highlighter = new BasicMoveHighlighter(piece, board);
    highlighter = new SpecialMoveDecorator(highlighter, piece);
    highlighter = new CaptureMoveDecorator(highlighter, piece, board);
    highlighter = new LegalMoveDecorator(highlighter, move -> isMoveSafe(piece, move));

    for (Map.Entry<Point, HighlightFlyweight> e : highlighter.highlight().entrySet()) {
        Point p = e.getKey();
        e.getValue().apply(squares[p.y][p.x]);
        highlighted.add(p);
    }
}

private void clearHighlights() {
    for (Point p : highlighted) {
        squares[p.y][p.x].setBackground(
                (p.y + p.x) % 2 == 0 ? theme.getLightColor() : theme.getDarkColor());
    }
    highlighted.clear();
}

private boolean isMoveSafe(Piece piece, Point move) {
    if (piece instanceof King king && Math.abs(move.x - piece.getX()) == 2
            && !king.isCastlingPathSafe(move.x, board, this)) {
        return false;
    }
    return !wouldBeInCheck(piece.getX(), piece.getY(), move.x, move.y, currentTurn);
}

private String squareName(int col, int row) {
    return "" + (char) ('a' + col) + (8 - row);
}

private void performValidatedMove(
        int fromCol, int fromRow,
        int col, int row) {

    Piece movingPiece = board[fromRow][fromCol];

    JPanel fromSquare = squares[fromRow][fromCol];
    JPanel clickedSquare = squares[row][col];

    boolean isEnPassant = false;
    Pawn capturedEnPassantPawn = null;

    if (movingPiece instanceof Pawn
            && Math.abs(col - fromCol) == 1
            && board[row][col] == null) {

        Piece adjacentPiece = board[fromRow][col];

        if (adjacentPiece instanceof Pawn) {
            isEnPassant = true;
            capturedEnPassantPawn = (Pawn) adjacentPiece;
        }
    }

    fromSquare.remove(selectedPieceLabel);
    fromSquare.setBorder(null);

    Component[] components = clickedSquare.getComponents();

    if (components.length > 0) {
        clickedSquare.remove(components[0]);
    }

    if (isEnPassant && capturedEnPassantPawn != null) {

        Component[] capturedComponents =
                squares[fromRow][col].getComponents();

        if (capturedComponents.length > 0) {
            squares[fromRow][col].remove(capturedComponents[0]);
        }

        board[fromRow][col] = null;

        squares[fromRow][col].revalidate();
        squares[fromRow][col].repaint();
    }

    clickedSquare.add(selectedPieceLabel, BorderLayout.CENTER);

    if (movingPiece instanceof King
            && Math.abs(col - fromCol) == 2) {

        boolean isKingside = col > fromCol;

        int rookFromCol = isKingside ? 7 : 0;
        int rookToCol = isKingside ? col - 1 : col + 1;

        Piece rook = board[fromRow][rookFromCol];

        if (rook instanceof Rook) {

            Component[] rookComponents =
                    squares[fromRow][rookFromCol].getComponents();

            if (rookComponents.length > 0) {

                JLabel rookLabel = (JLabel) rookComponents[0];

                squares[fromRow][rookFromCol].remove(rookLabel);

                squares[fromRow][rookToCol].add(
                        rookLabel, BorderLayout.CENTER);

                board[fromRow][rookToCol] = rook;
                board[fromRow][rookFromCol] = null;

                rook.setX(rookToCol);
                rook.setHasMoved(true);

                squares[fromRow][rookFromCol].revalidate();
                squares[fromRow][rookFromCol].repaint();

                squares[fromRow][rookToCol].revalidate();
                squares[fromRow][rookToCol].repaint();
            }
        }
    }

    board[row][col] = movingPiece;
    board[fromRow][fromCol] = null;

    movingPiece.setX(col);
    movingPiece.setY(row);
    movingPiece.setHasMoved(true);

    if (movingPiece instanceof Pawn
            && Math.abs(row - fromRow) == 2) {

        ((Pawn) movingPiece).markDoublePush(moveCount);
    }

    clearOldEnPassant(currentTurn);

    fromSquare.revalidate();
    fromSquare.repaint();

    clickedSquare.revalidate();
    clickedSquare.repaint();

    moveCount++;

    switchTurn();
    checkGameState();
}




    private void clearOldEnPassant(String color) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = board[row][col];
                if (piece instanceof Pawn pawn && piece.getColor().equals(color)) {
                    if (pawn.getLastMoveDoublePush() < moveCount - 1) {
                        pawn.clearEnPassant();
                    }
                }
            }
        }
    }

    private void switchTurn() {
        currentTurn = currentTurn.equals("white") ? "black" : "white";
        updateTurnLabel();
    }

    private void updateTurnLabel() {
        subject.setTurn(currentTurn);   // Observer: notifies TurnObserver
    }

    // Strategy: change the theme at run time and recolor the squares
    public void setTheme(BoardTheme theme) {
        this.theme = theme;
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                squares[row][col].setBackground(
                        (row + col) % 2 == 0 ? theme.getLightColor() : theme.getDarkColor());
            }
        }
        highlighted.clear();
    }

    private void showInvalidTurnMessage() {
        String wrongColor = currentTurn.equals("white") ? "Black" : "White";
        JOptionPane.showMessageDialog(window,
                "It's " + currentTurn + "'s turn! You cannot move " + wrongColor + " pieces.",
                "Invalid Turn",
                JOptionPane.WARNING_MESSAGE);
    }
}