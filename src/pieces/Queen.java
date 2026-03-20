package pieces;

import board.Board;

/**
 * Királynő bábutípus osztálya.
 */
public class Queen extends Piece{
    /**
     * Queen konstruktora, a kép utját a szín alappján állítja be.
     * @param x A bábu x koordinátája.
     * @param y A bábu y koordinátája.
     * @param color A bábu színe.
     */
    public Queen(int x, int y, COLOR color) {
        super(x, y, color, (color == COLOR.WHITE)
                ? "Assets/white-queen.png"
                : "Assets/black-queen.png");
    }
    /**
     * Ellenörzi, hogy a tervezett lépés szabályos-e.
     * @param targetX célpont x koordinátája.
     * @param targetY célpont y koordinátája.
     * @param board ezen a táblán.
     * @return Igaz, ha szabályos.
     */
    public boolean isValid(int targetX, int targetY, Board board) {
        if( !super.isValid(targetX, targetY, board) ) return false;
        Delta delta = new Delta(getX() ,getY(), targetX, targetY);
        return (delta.getX() == 0 || delta.getY() == 0) || Math.abs(delta.getX()) == Math.abs(delta.getY()); // Rook type movement or Bishop type movement
    }
}
