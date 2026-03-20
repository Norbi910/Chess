package tests;

import board.ChessBoardPanel;
import board.FENString;
import pieces.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class PieceTest {
    Piece piece;
    ChessBoardPanel chessBoardPanel;

    @BeforeEach
    void setup() {
        chessBoardPanel = new ChessBoardPanel(true, new FENString("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq"));
        piece = chessBoardPanel.getPieceAt(3,7);
    }
    @Test
    void testSetCoords() {
        int newX = 5;
        int newY = 6;
        piece.setCoords(newX, newY);
        assertTrue(newX == piece.getX() && newY == piece.getY());
    }
    @Test
    void testFreeWay(){
        int targetX = 7;
        int targetY = 3;
        assertFalse(piece.FreeWay(targetX, targetY, ChessBoardPanel.chessBoard));
        //but if we move the pawn out of the way
        chessBoardPanel.turn(4, 6, 4, 5);
        assertTrue(piece.FreeWay(targetX, targetY, ChessBoardPanel.chessBoard));

    }

}
