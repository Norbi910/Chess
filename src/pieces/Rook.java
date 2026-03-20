package pieces;

import board.Board;
/**
 * Bástya bábutípus osztálya.
 */
public class Rook extends Piece{
    /**
     * Rook konstruktora, a kép utját a szín alappján állítja be.
     * A canCastle változó eltárolja, tud-e sáncolni.
     * @param x A bábu x koordinátája.
     * @param y A bábu y koordinátája.
     * @param color A bábu színe.
     */
    private boolean canCastle = true;
    public Rook(int x, int y, COLOR color) {
        super(x, y, color, (color == COLOR.WHITE)
                ? "Assets/white-rook.png"
                : "Assets/black-rook.png");
    }

    /**
     * @param b erre az értékre állítja a sáncolási képességét.
     */
    public void setCastle(boolean b){
        canCastle = b;
    }

    /**
     * @return visszaadja a sáncolási képességét.
     */
    public boolean canCastle() {
        return canCastle;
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
        if(!super.isValid(targetX, targetY, board)) return false;
        Delta delta = new Delta(getX() ,getY(), targetX, targetY);
        return (delta.getX() == 0 || delta.getY() == 0); //works because both of them cant be zero
    }
    /**
     * Mozgatja a Bábut, a megadott (targetX, targetY) koorrdinátákra.
     * Hamisra állítja a canCastlet.
     * @param board ezen a táblán.
     */
    @Override
    public void moveTo(int targetX, int targetY, Board board) {
        super.moveTo(targetX, targetY, board);
        canCastle =false;
    }
}
