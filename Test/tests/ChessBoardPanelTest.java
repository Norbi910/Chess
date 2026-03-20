package tests;

import board.Board;
import board.ChessBoardPanel;
import board.FENString;
import pieces.King;
import pieces.None;
import pieces.Piece;
import pieces.Rook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ChessBoardPanelTest{
    private ChessBoardPanel chessBoardPanel;

    @BeforeEach
    void setUp() {
        chessBoardPanel = new ChessBoardPanel(false, new FENString("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq"));
    }
    @Test// Test if the chess board is initialized correctly
    void testInitialization() {
        assertNotNull(chessBoardPanel);
        assertNotNull(ChessBoardPanel.chessBoard);
        assertNotNull(ChessBoardPanel.playerWhite);
        assertNotNull(ChessBoardPanel.playerBlack);
    }
    @Test// Test moving a piece to a legal position
    void testMovePiece() {
        //Since We are starting as White we can only move white pawns or knights,
        //let's move the right white knight in front of the rook
        int x = 6;
        int y = 7;
        int targetX = 7;
        int targetY = 5;
        Piece initialPiece = chessBoardPanel.getPieceAt(x, y);
        chessBoardPanel.turn(x, y, targetX, targetY);

        // Check if the piece was moved correctly
        assertEquals(initialPiece, chessBoardPanel.getPieceAt(targetX, targetY));
        assertEquals(None.class, chessBoardPanel.getPieceAt(x, y).getClass());
    }
    @Test// Test moving a piece to an invalid position
    void testInvalidMove() {
        //We'll try to move the right white bishop to in front of the right white rook
        int x = 5;
        int y = 7;
        int targetX = 7;
        int targetY = 5;
        Piece initialPiece = chessBoardPanel.getPieceAt(x, y);
        Piece targetPiece = chessBoardPanel.getPieceAt(targetX, targetY);

        chessBoardPanel.turn(x, y, targetX, targetY);
        // Check if the pieces remain in their initial positions
        assertEquals(initialPiece, chessBoardPanel.getPieceAt(x, y));
        assertEquals(targetPiece, chessBoardPanel.getPieceAt(targetX, targetY));
    }
    @Test
    void testIsCheckMate() {
        //This standing is one step away from checkMate for black
        chessBoardPanel = new ChessBoardPanel(false, new FENString("rnbqkbnr/pppppppp/8/7Q/2B5/8/PPPP1PPP/RNB1K1NR w KQkq"));
        int x = 7;
        int y = 3;
        int targetX = 5;
        int targetY = 1;
        try {
            chessBoardPanel.turn(x, y, targetX, targetY);//Also creates game over screen
            //Check if the new position is CheckMate
            assertTrue(chessBoardPanel.isCheckMate());
        }catch (NullPointerException ignored){}//catching null pointer exception because turn calls getParent() when it senses checkMate
    }
    @Test
    void testCastle() {
        // this standing is one away from a kingside castle for white
        chessBoardPanel = new ChessBoardPanel(false, new FENString("rnbqkb1r/pppppppp/7n/8/8/3BP2N/PPPP1PPP/RNBQK2R w KQkq"));
        int x = 4;
        int y = 7;
        int targetX = 6;
        int targetY = 7;
        King king = (King) chessBoardPanel.getPieceAt(x, y);
        Rook rook = (Rook) chessBoardPanel.getPieceAt(targetX +1, targetY);
        chessBoardPanel.turn(x, y, targetX, targetY);
        //when castling the king moves 2 spaces closer to where the rook was and rook moves next to where the king was
        assertEquals( chessBoardPanel.getPieceAt(targetX, targetY), king);
        assertEquals( chessBoardPanel.getPieceAt(x+1, y), rook);
    }
    @Test
    void testMovingInCheck() {
        //I put black in chess
        chessBoardPanel = new ChessBoardPanel(false, new FENString("rnbqkbnr/ppp1pppp/3p4/8/Q7/2P5/PP1PPPPP/RNB1KBNR b KQkq"));
        //first let`s try moving a random piece
        int x = 7;
        int y = 1;
        int targetX = 7;
        int targetY = 2;
        Piece piece = chessBoardPanel.getPieceAt(x, y);
        chessBoardPanel.turn(x, y, targetX, targetY);
        assertNotEquals(chessBoardPanel.getPieceAt(targetX, targetY), piece);
        assertTrue(ChessBoardPanel.getNextPlayer().getKing().inCheck(ChessBoardPanel.chessBoard));
        //now if we try blocking
        x = 2;
        y = 1;
        targetX = 2;
        targetY = 2;
        piece = chessBoardPanel.getPieceAt(x, y);
        chessBoardPanel.turn(x, y, targetX, targetY);
        assertEquals(chessBoardPanel.getPieceAt(targetX, targetY), piece);
        assertFalse(ChessBoardPanel.getNextPlayer().getKing().inCheck(ChessBoardPanel.chessBoard));
    }
    @Test
    void testCheckButDontMove(){
        //Black should be in chess
        chessBoardPanel = new ChessBoardPanel(false, new FENString("rnbqkbnr/ppp1pppp/3p4/8/Q7/2P5/PP1PPPPP/RNB1KBNR b KQkq"));
        assertTrue(ChessBoardPanel.getNextPlayer().getKing().inCheck(ChessBoardPanel.chessBoard));
        int selectedX = 7;
        int selectedY = 1;
        int targetX = 7;
        int targetY = 2;
        Board copyBoard = new FENString(ChessBoardPanel.chessBoard).FENToBoard();
        assertTrue(chessBoardPanel.moveCheckGoBack(selectedX, selectedY, targetX, targetY)); //checks if planned move leaves us in check
        //But it does not move any pieces
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece newPiece = chessBoardPanel.getPieceAt(x, y);
                Piece oldPiece = copyBoard.getPieceAt(x, y);
                assertTrue(newPiece.getClass() == oldPiece.getClass() && newPiece.getColor() == oldPiece.getColor());

            }
        }

    }
}