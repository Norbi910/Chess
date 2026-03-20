package pieces;

import board.Board;
/**
 * Paraszt bábutípus osztálya.
 */
public class Pawn extends Piece{
    private boolean firstMove = true;
    /**
     * Pawn konstruktora, a kép utját a szín alappján állítja be.
     * A firstMove változó eltárolja, hogy lépett-e már.
     * @param x A bábu x koordinátája.
     * @param y A bábu y koordinátája.
     * @param color A bábu színe.
     */
    public Pawn(int x, int y, COLOR color) {
        super(x, y, color, (color == COLOR.WHITE)
                                ? "Assets/white-pawn.png"
                                : "Assets/black-pawn.png");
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
        Delta delta = new Delta(getX(), getY(), targetX, targetY);
        Piece target =  board.getPieceAt(targetX, targetY);
        if(firstMove && target.getClass() == None.class && delta.getX() == 0 && ((getColor() == COLOR.WHITE)? delta.getY() == -2 : delta.getY() == 2)){//if it`s the first move it can move 2 squares fwd
            return true;
        }
        if (getColor() == COLOR.BLACK && delta.getY() == 1 ){ //If pawn is black and moves 1 square forward
            if (Math.abs(delta.getX()) == 1 && target.getColor() == COLOR.WHITE) { //if it also steps 1 to the side and takes out an opposing piece
                return true;
            }
            return(delta.getX() == 0 && target.getClass() == None.class); // if it`s not attacking and just takes a single step forward
        }
        else if(getColor() == COLOR.WHITE && (delta.getY() == -1)){ //Pawn is white and moves fwd 1 square
            if (Math.abs(delta.getX()) == 1 && target.getColor() == COLOR.BLACK) // and takes 1 step to the side to take out a black piece
                return true;
            return(delta.getX() == 0 && target.getClass() == None.class); //not attacking, just moves a single step fwd
        }
        return false;
    }

    /**
     * Mozgatja a Bábut, a megadott (targetX, targetY) koorrdinátákra.
     * Hamisra állítja a firstMovet.
     * @param board ezen a táblán.
     */
    @Override
    public void moveTo(int targetX, int targetY, Board board) {
        super.moveTo(targetX, targetY, board);
        firstMove = false;
    }
}
