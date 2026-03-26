package GameLogic;

import Pieces.Piece;
import Util.Coordinate;
import View.ChessFrame;
import View.EndScreen;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Logic {
    //Ez a jelenlegi játékállás
    public Board chessBoard;
    //Fehérjátékos.
    public Player playerWhite;
    // Feketejátékos.
    public Player playerBlack;

    public Coordinate selected;
    public ChessFrame frame;


    public Logic(boolean onePlayer, Board board, ChessFrame panel) {
        chessBoard = board;
        playerWhite = new Player(Util.COLOR.WHITE, chessBoard);
        if (onePlayer) {playerBlack = new AI(chessBoard);}
        else {playerBlack = new Player(Util.COLOR.BLACK, chessBoard);}
        this.frame = panel;
    }


    private Player currentPlayer(){
        return (chessBoard.getCurrentPlayer() == Util.COLOR.WHITE) ? playerWhite : playerBlack;
    }



    public void turn(Coordinate target){
        Piece selectedPiece = chessBoard.getPieceAt(selected);
        if (!isLegalMove(selected, target)) return;

        chessBoard.movePieceTo(target, selectedPiece, selected);
        chessBoard.nextPlayer();

        if(isCheckMate()) {
            chessBoard.nextPlayer();
            frame.gameOver(chessBoard.getCurrentPlayer());
        }
    }

    private boolean checkIfStillInCheck(Coordinate from, Coordinate target) {
        Piece selectedPiece = chessBoard.getPieceAt(from);
        Piece targetPiece = chessBoard.getPieceAt(target);

        chessBoard.movePieceTo(target, selectedPiece, from);

        boolean inCheck = currentPlayer().getKing().inCheck(chessBoard);
        chessBoard.movePieceTo(from, selectedPiece, target);
        chessBoard.movePieceTo(target, targetPiece, null);
        return inCheck;
    }

    private boolean isLegalMove(Coordinate from, Coordinate target) {
        Piece selectedPiece = chessBoard.getPieceAt(from);
        Piece targetPiece = chessBoard.getPieceAt(target);

        if (selectedPiece == null || selectedPiece.getColor() != chessBoard.getCurrentPlayer()) return false; // wrong color
        if (targetPiece != null && selectedPiece.getColor() == targetPiece.getColor()) return false; // attacking own piece
        if (!selectedPiece.isMoveValid(target.subtract(from), targetPiece)) return false; //invalid move for piece
        if (pieceInTheWay(from, target)) return false; // Piece in the way of movement
        if (checkIfStillInCheck(from, target)) return false; // still in check after move

        return true;
    }

    public boolean pieceInTheWay(Coordinate from, Coordinate target) {
        if (chessBoard.getPieceAt(from).canJump) return false;
        Coordinate delta = target.subtract(from);
        Coordinate curr = delta.add(delta.boardNormalize());
        while (!curr.equals(target)) {
            if (chessBoard.getPieceAt(curr) != null) return false;
            curr = curr.add(delta.boardNormalize());
        }
        return true;
    }

    /**
     * Megvizsgálja, hogy a soron lévő játékos sakkmattot kapott-e.
     * @return Igaz, ha a soron lévő játékos sakkmattot kapott.
     */
    public boolean isCheckMate(){
        if(!currentPlayer().getKing().inCheck(chessBoard)) return false;
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Coordinate from = new Coordinate(x,y);
                Piece piece = chessBoard.getPieceAt(from);
                if (piece == null || piece.getColor() != chessBoard.getCurrentPlayer()) continue;
                for (int targetX = 0; targetX < 8; targetX++) {
                    for (int targetY = 0; targetY < 8; targetY++) {
                        Coordinate target = new Coordinate(targetX, targetY);
                        if (isLegalMove(from, target)) return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Ez figyeli, hogy mikor és hova kattintunk a képernyőn, majd ez alapján lépteti a bábúkat.
     */
    private class ChessMouseListener extends MouseAdapter {
        @Override
        public void mousePressed(MouseEvent event) {
            Coordinate target = new Coordinate(event.getX() / ChessFrame.CELL_SIZE, event.getY() / ChessFrame.CELL_SIZE);
            //Ha még nem választottunk léptetni való bábut.
            if (selected == null && chessBoard.getPieceAt(target) != null) {
                selected = target;
                return;
            }
            turn(target);
            selected = null;
            frame.repaint();

        }
    }

}
