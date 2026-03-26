package Pieces;

import Util.Coordinate;
import Util.Delta;
import GameLogic.Board;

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
    public Knight(Util.COLOR color) {
        super( color, (color == Util.COLOR.WHITE)
                ? "Assets/white-knight.png"
                : "Assets/black-knight.png");
        canJump = true;
    }

    @Override
    public boolean isMoveValid(Coordinate delta, Piece target) {
        return ((Math.abs(delta.x) == 1 && Math.abs(delta.y) == 2) ||
                (Math.abs(delta.x) == 2 && Math.abs(delta.y) == 1));
    }
}