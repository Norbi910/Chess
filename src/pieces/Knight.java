package pieces;

import board.Board;

/**
 * Ló bábutípus osztálya.
 */
public class Knight extends Piece{
    /**
     * Knight konstruktora, a kép utját a szín alappján állítja be.
     * @param x A bábu x koordinátája.
     * @param y A bábu y koordinátája.
     * @param color A bábu színe.
     */
    public Knight(int x, int y, COLOR color) {
        super(x, y, color, (color == COLOR.WHITE)
                ? "Assets/white-knight.png"
                : "Assets/black-knight.png");
    }
    /**
     * Ellenörzi, hogy a tervezett lépés szabályos-e.
     * @param targetX célpont x koordinátája.
     * @param targetY célpont y koordinátája.
     * @param board ezen a táblán.
     * @return Igaz, ha szabályos.
     */
    @Override
    public boolean isValid(int targetX, int targetY, Board board) {
        Delta delta = new Delta(getX(), getY(), targetX, targetY);
        if ((getX() == targetX && getY() == targetY) || board.getPieceAt(targetX, targetY).getColor() == getColor()) return false; // if same square or ally piece
        return ((Math.abs(delta.getX()) == 1 && Math.abs(delta.getY()) == 2) ||
                (Math.abs(delta.getX()) == 2 && Math.abs(delta.getY()) == 1));

    }

}