package pieces;

import board.Board;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;
import java.io.IOException;

/**
 * Az ősszes bábútipus Szülőosztálya.
 * Eltároljuk a pozícióját(x, y), színét és képét.
 */
public abstract class Piece {
    private int x;
    private int y;
    private final COLOR color;
    private final Image image;

    /**
     * Piece konstruktora.
     * @param x A bábu x koordinátája.
     * @param y A bábu y koordinátája.
     * @param color A bábu színe.
     * @param imgPath A bábu képének helye, amiből itt képet csinál.
     */
    public Piece(int x, int y, COLOR color, String imgPath) {
        try {
            this.image = ImageIO.read(new File(imgPath));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.color = color;
        this.x = x;
        this.y = y;
    }

    /**
     * @return visszaadja a Bábu x koordinátáját.
     */
    public int getX() {
        return x;
    }
    /**
     * @return visszaadja a Bábu y koordinátáját.
     */
    public int getY() {
        return y;
    }

    /**
     * Beállítja a Bábu koordinátáit.
     */
    public void setCoords(int x, int y){
        this.x = x;
        this.y = y;
     }
    /**
     * @return visszaadja a Bábu színét.
     */
    public COLOR getColor() {
        return color;
    }
    /**
     * @return visszaadja a Bábu képét.
     */
    public Image getImage() {
        return image;
    }

    /**
     * Mozgatja a Bábut, a megadott (targetX, targetY) koorrdinátákra.
     * @param board ezen a táblán.
     */
    public void moveTo(int targetX, int targetY, Board board) {
        board.setPieceAt(targetX, targetY, this);
        board.setPieceAt(getX(), getY(), new None(getX(), getY()));
        setCoords(targetX, targetY);
    }

    /**
     * Ellenörzi, hogy a tervezett lépés szabályos-e.
     * @param targetX célpont x koordinátája.
     * @param targetY célpont y koordinátája.
     * @param board ezen a táblán.
     * @return Igaz, ha szabályos.
     */
    public boolean isValid(int targetX, int targetY, Board board){
        if ((x == targetX && y == targetY) || board.getPieceAt(targetX, targetY).getColor() == getColor()) return false; // if same square or ally piece
        return FreeWay(targetX, targetY, board);// if both the deltaX and deltaY coordinates have the same abs it means it`s going in a 45deg line
    }

    /**
     * Ellenőrzi hogy a bábú át akar-e lépni egy másik bábú felett a célpontba jutáshoz.
     * @param targetX célpont x koordinátája.
     * @param targetY célpont y koordinátája.
     * @param board ezen a táblán.
     * @return Igaz, ha szabad az utja.
     */
    public boolean FreeWay(int targetX, int targetY, Board board){
        Delta delta = new Delta(x, y, targetX, targetY);
        int localX = x + Integer.signum(delta.getX());
        int localY = y + Integer.signum(delta.getY());
        while (localX != targetX || localY != targetY ) {
            if( localX == -1 || localY == -1 || localX == 8 || localY ==8) break;
            if (board.getPieceAt(localX, localY).getClass() != None.class) return false;
            localX += Integer.signum(delta.getX());
            localY += Integer.signum(delta.getY());  //Adds 1 (or 0) to both directions according to delta
        }
        return true;
    }
}
