package GameLogic;

import Pieces.Piece;
import Util.COLOR;
import Util.Coordinate;

/**
 * Ez a classban tároljuk a játékállást
 */
public class Board {
    //A sakktábla állása.
    private final Piece[][] board;
    //A soron lévő játékos színe.
    private COLOR nextPlayer;
    private Coordinate enPassant;
    // The color of the player whose pawn made en Passant available
    private COLOR enPassantPlayer;

    /**
     * Board konstruktora.
     * @param pieces sakktábla bábuinak állása.
     */
    public Board(Piece[][] pieces) {
        board = pieces;
    }

    /**
     * Megkeresi a bábút x, y pozícióban.
     * @param x A keresett Bábú x pozíciója.
     * @param y A keresett Bábú y pozíciója.
     * @return Visszaadja az x, y ban lévő bábut.
     */
    public Piece getPieceAt(Coordinate pos) {
        return board[pos.x][pos.y];
    }
    /**
     * Átállítja az x, y pozícióban lévő bábút a megadottra.
     * @param x Az átállítandó bábú x pozíciója.
     * @param y Az átállítandó bábú y pozíciója.
     * @param piece Az beállítandó bábú.
     */
    public void movePieceTo(Coordinate targetPos, Piece piece , Coordinate originPos) {
        board[targetPos.x][targetPos.y] = piece;
        if (originPos == null) return;
        board[originPos.x][originPos.y] = null;
    }
    /**
     * Átadja a kört a következő játékosnak.
     */
    public void nextPlayer(){
        nextPlayer = ((nextPlayer == COLOR.WHITE)? COLOR.BLACK : COLOR.WHITE);
        if (nextPlayer == enPassantPlayer) {
            enPassant = null;
            enPassantPlayer = null;
        }
    }
    /**
     * Megkeresi a soron lévő játékost.
     * @return visszaadja a soron lévő játékos színét.
     */
    public COLOR getCurrentPlayer() {
        return nextPlayer;
    }

    public void setCurrentPlayer(COLOR player) {
        nextPlayer = player;
    }

    public Coordinate getEnPassant(COLOR attackingPlayer) {
        if (attackingPlayer != enPassantPlayer)
            return enPassant;
        return null;
    }

    public void setEnPassant(Coordinate pos, COLOR player) {
        enPassant = pos;
        enPassantPlayer = player;
    }
}


