package board;

import pieces.COLOR;
import pieces.King;
import pieces.Piece;

import java.util.ArrayList;

/**
 * A játékosok információit tároljuk itt.
 * Milyen színű, melik táblához tartozik, a királyát.
 */
public class Player {
    private final COLOR color;
    private King king;
    protected final Board board;

    /**
     * Player konstruktora, ez keresi meg a  királyát a szín és tábla alapján.
     * @param color megadja melyik színű a játékos.
     * @param b melyik táblához tartozik.
     */
    public Player(COLOR color, Board b) {
        this.color = color;
        this.board = b;
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = board.getPieceAt(x, y);
                if(piece.getClass() == King.class &&  piece.getColor() == this.color){
                    king = (King) piece;
                }
            }
        }
    }

    /**
     * @return visszaadja a játékos színét.
     */
    public COLOR getColor() {
        return color;
    }

    /**
     * @return visszaadja a játékos királyát.
     */
    public King getKing() {
        return king;
    }

    /**
     * legenerálja az összes lehetséges lépést (csak AI-nál működik).
     */
    public void generateLegalMoves(){
        //abstract függvény az AI miatt.
    }

    /**
     * Véletlenszerűen lép egyet a generált lépések közül (csak AI-nál működik).
     */
    public void step(){
        //abstract függvény az AI miatt.
    }

    /**
     * @return visszaadja a legenerált lépéseket
     */
    public ArrayList<Move> getLegalMoves() {
        return new ArrayList<>();
    }

    /**
     * beállítja a legenerált lépéseket (csak AI-nál működik).
     * @param legalMoves Erre állítja be.
     */
    public void setLegalMoves(ArrayList<Move> legalMoves) {
        //abstract függvény az AI miatt.
    }
}
