package Pieces;

import Util.Coordinate;
import Util.Delta;
import GameLogic.Board;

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
    public Queen(Util.COLOR color) {
        super(color, (color == Util.COLOR.WHITE)
                ? "Assets/white-queen.png"
                : "Assets/black-queen.png");
    }

    @Override
    public boolean isMoveValid(Coordinate delta, Piece target) {
        return (delta.x == 0 || delta.y == 0) || Math.abs(delta.x) == Math.abs(delta.y); // Rook type movement or Bishop type movement
    }
}
