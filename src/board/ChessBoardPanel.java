package board;

import pieces.COLOR;
import pieces.None;
import pieces.Piece;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

/**
 * @class ChessBoardPanel
 * @brief Ebben a panelben fut az egész játék. Illetve itt tároljuk el a jelenlegi játékállást és futtatjuk a sakk logikát.
 */
public class ChessBoardPanel extends JPanel {
     //Ez a jelenlegi játékállás
    public static Board chessBoard;
     //Fehérjátékos.
    public static Player playerWhite;
     // Feketejátékos.
    public static Player playerBlack;

    /**
     * ChessBoardPanel konstruktora
     * @param onePlayer megadja hogy, egy-, vagy kétjátékos módban indítjuk a játékot.
     * @param fs a játékállás FEN kódja, ez tárolja a kezdő játékállást.
     */
    public ChessBoardPanel(boolean onePlayer, FENString fs){
        chessBoard= fs.FENToBoard();
        playerWhite = new Player(COLOR.WHITE, chessBoard);
        if (onePlayer) {playerBlack = new AI(chessBoard);}
        else {playerBlack = new Player(COLOR.BLACK, chessBoard);}
        addMouseListener(new ChessMouseListener());
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawChessBoard(g);
        drawPieces(g);
    }

    /**
     * Megrajzolja a sakktáblát a képernyőre.
     * @param g Graphics elem
     */
    private void drawChessBoard(Graphics g) {
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                boolean isLightSquare = (x + y) % 2 == 0;
                g.setColor((isLightSquare) ? new Color(255, 228, 196) : new Color(160, 82, 45));
                g.fillRect(x * ChessFrame.CELL_SIZE, y * ChessFrame.CELL_SIZE, ChessFrame.CELL_SIZE, ChessFrame.CELL_SIZE);
            }
        }
    }

    /**
     * Kirajzolja a táblára a sakkbábúkat.
     * @param g Graphics eleme.
     */
    private void drawPieces(Graphics g) {
        for (int x = 0; x < 8; ++x) {
            for (int y = 0; y < 8; ++y) {
                ChessComponent piece = new ChessComponent(x, y, chessBoard.getPieceAt(x,y).getImage());
                add(piece);
                piece.draw(g);
            }
        }
    }

    /**
     * Megkeresi a soron lévő játékost.
     * @return visszaadja a soron lévő játékost.
     */
    public static Player getNextPlayer(){
        return (chessBoard.getNextPlayer() == COLOR.WHITE) ? playerWhite : playerBlack;
    }
    /**
     * Átadja a kört a következő játékosnak.
     */
    public void nextPlayer(){
        chessBoard.nextPlayer();
    }

    /**
     * Átállítja az x, y pozícióban lévő bábút a megadottra.
     * @param x Az átállítandó bábú x pozíciója.
     * @param y Az átállítandó bábú y pozíciója.
     * @param piece Az beállítandó bábú.
     */
    public void setPieceAt(int x, int y, Piece piece){
        chessBoard.setPieceAt(x, y, piece);
    }

    /**
     * Megkeresi a bábút x, y pozícióban.
     * @param x A keresett Bábú x pozíciója.
     * @param y A keresett Bábú y pozíciója.
     * @return Visszaadja az x, y ban lévő bábut.
     */
    public Piece getPieceAt(int x, int y){
         return chessBoard.getPieceAt(x, y);
    }

    /**
     * Megvizsgálja, hogy a soron lévő játékos sakkmattot kapott-e.
     * @return Igaz, ha a soron lévő játékos sakkmattot kapott.
     */
    public boolean isCheckMate(){
        if(!getNextPlayer().getKing().inCheck(chessBoard)) return false;
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = chessBoard.getPieceAt(x, y);
                if (piece.getClass() != None.class && piece.getColor() == getNextPlayer().getColor()) {
                    for (int targetX = 0; targetX < 8; targetX++) {
                        for (int targetY = 0; targetY < 8; targetY++) {
                            if (piece.isValid(targetX, targetY, chessBoard)) {
                                boolean inCheck = moveCheckGoBack(x,y, targetX, targetY);
                                if (!inCheck) return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    /**
     * Szimulál egy lépést és megnézi a soron lévő játékos, sakkban van-e.
     * @param selectedX A mozgatni kívánt bábunk x pozíciója.
     * @param selectedY A mozgatni kívánt bábunk y pozíciója.
     * @param targetX A célpontunk x pozíciója.
     * @param targetY A célpontunk y pozíciója.
     * @return Ha a soron lévő játékos sakkban van Igaz.
     */
    public boolean moveCheckGoBack(int selectedX, int selectedY, int targetX, int targetY) {
        Piece selectedPiece = getPieceAt(selectedX, selectedY);
        Piece targetPiece = getPieceAt(targetX, targetY);
        setPieceAt(targetX, targetY, selectedPiece);
        setPieceAt(selectedX, selectedY, targetPiece);
        selectedPiece.setCoords(targetX, targetY);
        targetPiece.setCoords(selectedX, selectedY);
        boolean inCheck = getNextPlayer().getKing().inCheck(chessBoard);
        setPieceAt(selectedX, selectedY, selectedPiece);
        setPieceAt(targetX, targetY, targetPiece);
        selectedPiece.setCoords(selectedX, selectedY);
        targetPiece.setCoords(targetX, targetY);
        return inCheck;
    }

    /**
     * Megpróbál lépni a kiválaszott bábúval a kiválasztott helyre.
     * @param selectedX A kiválaszott bábú x koordinátája.
     * @param selectedY A kiválaszott bábú y koordinátája.
     * @param targetX A kiválaszott hely x koordinátája.
     * @param targetY A kiválaszott hely y koordinátája.
     */
    public void turn(int selectedX, int selectedY, int targetX, int targetY){
        Piece selectedPiece =chessBoard.getPieceAt(selectedX, selectedY);
        if (selectedPiece.getColor() == chessBoard.getNextPlayer() && selectedPiece.getClass() != None.class && selectedPiece.isValid(targetX, targetY, chessBoard)) {
            boolean inCheck = moveCheckGoBack(selectedX,selectedY, targetX, targetY);
            if (inCheck) System.out.println(getNextPlayer() + " is in check");
            if(!inCheck) {
                selectedPiece.moveTo(targetX, targetY, chessBoard);
                nextPlayer();
            }
            // Ha ezzel a lépéssel sakkmattba tette az ellenkező játékost, vége a játéknak.
            if(isCheckMate()){
                nextPlayer();
                new EndScreen(getNextPlayer().getColor());
                getParent().getParent().getParent().getParent().setVisible(false);
            }
        }
    }

    /**
     * Ez egy segédfüggvény az AI számára ami kiszűri az olyan lépéseket, amelyekkel nem tudna kilépni sakkból.
     * @param legalMoves az AI által legenerált lépések tömbje.
     * @return A kiszűrt lépések tömbje.
     */
    public ArrayList<Move> filterLegalMoves(ArrayList<Move> legalMoves) {
        ArrayList<Move> removable = new ArrayList<>();
        for (Move move : legalMoves) {
            if (moveCheckGoBack(move.getSelectedPiece().getX(), move.getSelectedPiece().getY(), move.getTargetPiece().getX(), move.getTargetPiece().getY())) {
                removable.add(move);
            }
        }
        for (Move move : removable) {
            legalMoves.remove(move);
        }
        return legalMoves;
    }

    /**
     * Ez figyeli, hogy mikor és hova kattintunk a képernyőn, majd ez alapján lépteti a bábúkat.
     */
    private class ChessMouseListener extends MouseAdapter {
        private int selectedX = -1;

        private int selectedY = -1;

        /**
         * Ha kattintunk az egérrel akkor érzékeli, hova és az alapján léptet.
         * Itt fut az AI lépése is.
         * @param event the event to be processed
         */
        @Override
        public void mousePressed(MouseEvent event) {
            int targetX;
            targetX = event.getX() / ChessFrame.CELL_SIZE;
            int targetY = event.getY() / ChessFrame.CELL_SIZE;
            //Ha még nem választottunk léptetni való bábut.
            if (selectedX == -1) {
                if (chessBoard.getPieceAt(targetX, targetY).getClass() !=None.class) {
                    selectedX = targetX;
                    selectedY = targetY;
                }
            //Ha már kiválasztottuk, melyik bábuval lépünk, és hogy hova
            } else{
                turn(selectedX, selectedY, targetX, targetY);
                selectedX = -1;
                selectedY = -1;
                getParent().getParent().getParent().getParent().repaint();
                //AI lépése
                if(getNextPlayer() == playerBlack && playerBlack.getClass() == AI.class) {
                    playerBlack.generateLegalMoves();
                    ArrayList<Move> legalMoves = filterLegalMoves(playerBlack.getLegalMoves());
                    playerBlack.setLegalMoves(legalMoves);
                    if (legalMoves.isEmpty()) {
                        nextPlayer();
                        new EndScreen(getNextPlayer().getColor());
                        getParent().getParent().getParent().getParent().setVisible(false);
                    }
                    playerBlack.step();
                    nextPlayer();
                    selectedX = -1;
                    selectedY = -1;
                    getParent().getParent().getParent().getParent().repaint();
                }
            }
        }




    }
}
