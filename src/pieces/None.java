package pieces;

import board.Board;

/**
 *Az üres helyek osztálya.
 */
public class None extends Piece{
    /**
     *None konstruktora, a kép utját itt állítja be.
     *@param x A nem bábu x koordinátája.
     *@param y A nem bábu y koordinátája.
     */
    public None (int x, int y){
        super(x, y, null, "Assets/empty.png");
    }

    /**
     * Ellenörzi, hogy a tervezett lépés szabályos-e.
     * Biztonság kedvéért létezik.
     * @return mindig hamis, úgyse léphet.
     */
    @Override
    public boolean isValid(int x, int y, Board board) {
        return false;
    }
}
