package Pieces;

import Util.Coordinate;
import Util.Delta;
import GameLogic.Board;
/**
 * Bástya bábutípus osztálya.
 */
public class Rook extends Piece{

    public Rook( Util.COLOR color) {
        super( color, (color == Util.COLOR.WHITE)
                ? "Assets/white-rook.png"
                : "Assets/black-rook.png");
    }

    @Override
    public boolean isMoveValid(Coordinate delta, Piece target) {
        return (delta.x == 0 || delta.y == 0); //works because both of them cant be zero
    }
}
