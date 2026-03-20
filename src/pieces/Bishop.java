package pieces;

import board.*;

/**
 * Futó bábutípus osztálya.
 */
public class Bishop extends Piece{
    /**
     * Bishop konstruktora, a kép utját a szín alappján állítja be.
     * @param x A bábu x koordinátája.
     * @param y A bábu y koordinátája.
     * @param color A bábu színe.
     */
    public Bishop(int x, int y, COLOR color) {
        super(x, y, color, (color == COLOR.WHITE)
                ? "Assets/white-bishop.png"
                : "Assets/black-bishop.png");
    }
    /**
     * Ellenörzi, hogy a tervezett lépés szabályos-e.
     * @param targetX célpont x koordinátája.
     * @param targetY célpont y koordinátája.
     * @param board ezen a táblán.
     * @return Igaz, ha szabályos.
     */
    public boolean isValid(int targetX, int targetY, Board board) {
        if(!super.isValid(targetX, targetY, board)) return false;
        Delta delta = new Delta(getX() ,getY(), targetX, targetY);
        return (Math.abs(delta.getX()) == Math.abs(delta.getY()));
    }
}
