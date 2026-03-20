package board;

import pieces.COLOR;
import pieces.Piece;

/**
 * Ez a classban tároljuk a játékállást
 */
public class Board {
    //A sakktábla állása.
    private final Piece[][] board;
    //A soron lévő játékos színe.
    private COLOR nextPlayer;

    /**
     * Board konstruktora.
     * @param pieces sakktábla bábuinak állása.
     */
    public Board(Piece[][] pieces) {
        board = pieces;
    }

    /**
     * Beállítja a következő játékost.
     * @param nextPlayer a következő játékos színe.
     */
    public void setNextPlayer(COLOR nextPlayer) {
        this.nextPlayer = nextPlayer;
    }

    /**
     * Megkeresi a bábút x, y pozícióban.
     * @param x A keresett Bábú x pozíciója.
     * @param y A keresett Bábú y pozíciója.
     * @return Visszaadja az x, y ban lévő bábut.
     */
    public Piece getPieceAt(int x, int y) {
        return board[x][y];
    }
    /**
     * Átállítja az x, y pozícióban lévő bábút a megadottra.
     * @param x Az átállítandó bábú x pozíciója.
     * @param y Az átállítandó bábú y pozíciója.
     * @param piece Az beállítandó bábú.
     */
    public void setPieceAt(int x, int y, Piece piece) {
        board[x][y] = piece;
    }
    /**
     * Átadja a kört a következő játékosnak.
     */
    public void nextPlayer(){
        setNextPlayer((nextPlayer == COLOR.WHITE)? COLOR.BLACK : COLOR.WHITE);

    } /**
     * Megkeresi a soron lévő játékost.
     * @return visszaadja a soron lévő játékos színét.
     */
    public COLOR getNextPlayer() {
        return nextPlayer;
    }
}


