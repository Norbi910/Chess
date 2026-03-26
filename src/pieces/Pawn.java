package Pieces;

import Util.Coordinate;
import Util.Delta;
import GameLogic.Board;
/**
 * Paraszt bábutípus osztálya.
 */
public class Pawn extends Piece{
    private final int up;
    /**
     * Pawn konstruktora, a kép utját a szín alappján állítja be.
     * A firstMove változó eltárolja, hogy lépett-e már.
     * @param x A bábu x koordinátája.
     * @param y A bábu y koordinátája.
     * @param color A bábu színe.
     */
    public Pawn(Util.COLOR color) {
        super(color, (color == Util.COLOR.WHITE)
                                ? "Assets/white-pawn.png"
                                : "Assets/black-pawn.png");
        up = (color == Util.COLOR.WHITE) ? 1: -1;
    }


    @Override
    public boolean isMoveValid(Coordinate delta, Piece target) {
        if (target == null) {
            return delta.equals(new Coordinate(0, up)) || (delta.equals(new Coordinate(0, up * 2)) && !hasMoved());
        }
        return delta.equals(new Coordinate(-1, up)) || delta.equals(new Coordinate(1, up));
    }

}
