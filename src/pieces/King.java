package Pieces;

import Util.Coordinate;
import Util.Delta;
import GameLogic.Board;
/**
 * Király bábutípus osztálya.
 */
public class King extends Piece{
    /**
     * King konstruktora, a kép utját a szín alappján állítja be.
     * A canCastle változó eltárolja, tud-e sáncolni.
     * @param x A bábu x koordinátája.
     * @param y A bábu y koordinátája.
     * @param color A bábu színe.
     */
    public King(Util.COLOR color) {
        super(color, (color == Util.COLOR.WHITE)
                ? "Assets/white-king.png"
                : "Assets/black-king.png");
    }

    /**
     * Ellenörzi, hogy a tervezett lépés szabályos-e.
     * @param targetX célpont x koordinátája.
     * @param targetY célpont y koordinátája.
     * @param board ezen a táblán.
     * @return Igaz, ha szabályos.
     */

    @Override
    public boolean isMoveValid(Coordinate delta, Piece piece) {
        if(Math.abs(delta.x) == 2 && delta.y == 0 && !hasMoved()) return true; // TODO check castle
        return(Math.abs(delta.x) <= 1 && Math.abs(delta.y) <=1); // both the x and y coords are less than 1 means it can only step to a neighbouring square
    }

    /**
     * Ellenőrzi sáncolhat-e az adott irányba.
     * @param targetX a király célpontjának x koordinátája.
     * @param targetY a király célpontjának y koordinátája.
     * @param board ezen a táblán.
     * @return Igaz,ha sáncolhat oda.
     */
    private boolean Castle(int targetX, int targetY, Board board) {
        Rook kingSide= null;
        if(board.getPieceAt(7,targetY).getClass() == Rook.class) kingSide= (Rook) board.getPieceAt(7,targetY);
        Rook queenSide = null;
        if(board.getPieceAt(0,targetY).getClass() == Rook.class) queenSide= (Rook) board.getPieceAt(0,targetY);
        if(kingSide == null && queenSide == null) return false; // if both are null, no point to continue
        Delta delta = new Delta(getX() ,getY(), targetX, targetY);
        if (delta.getX() == 2 && kingSide != null && kingSide.getColor() == getColor() && kingSide.canCastle()){ //Kingside
            if(FreeWay(6, getY(), board)){
                //TODO add check checking along path king takes
                if(castleAllowed(getX() +1 ,getY(), board) && castleAllowed(getX() +2 ,getY(), board)) {
                    kingSide.moveTo(getX() + 1, getY(), board);
                    return true;
                }
            }return false;
        } else if (delta.getX() == -2 && queenSide != null && queenSide.getColor() == getColor() && queenSide.canCastle()) { //Queenside
            if(FreeWay(1, getY(), board)){
                //TODO add check checking along path king takes
                if(castleAllowed(getX() -1 ,getY(), board) && castleAllowed(getX() -2 ,getY(), board)) {
                    queenSide.moveTo(getX() - 1, getY(), board);
                    return true;
                }
            }return false;
        }
        return false;
    }

    /**
     *A Castle segédfüggvénye
     */
    private boolean castleAllowed(int targetX, int targetY, Board board){
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = board.getPieceAt(x, y);
                if (piece.getClass() != None.class && piece.getColor() != getColor()) {
                    if (piece.isValid(targetX, targetY, board)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }


    /**
     * Megnézi, hogy ez a király sakkban van-e.
     * @param board ezen a táblán.
     * @return Igaz, ha sakkban van.
     */
    public boolean inCheck(Board board){
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = board.getPieceAt(x, y);
                if(piece.getClass() != None.class &&  piece.getColor() != getColor()){
                    if(piece.isValid(getX() ,getY(), board)) {
                        canCastle = false;
                        return true;
                    }
                }
            }
        }
        return false;
    }

}
