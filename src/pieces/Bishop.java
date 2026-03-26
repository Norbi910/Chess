package Pieces;

import Util.Coordinate;
import Util.Delta;
import GameLogic.*;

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
    public Bishop(Util.COLOR color) {
        super(color, (color == Util.COLOR.WHITE)
                ? "Assets/white-bishop.png"
                : "Assets/black-bishop.png");
    }

    @Override
    public boolean isMoveValid(Coordinate delta, Piece target) {
        return Math.abs(delta.x) == Math.abs(delta.y);
    }
}
