package Pieces;

import Util.*;
import GameLogic.Board;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;
import java.io.IOException;

/**
 * Az ősszes bábútipus Szülőosztálya.
 * Eltároljuk a pozícióját(x, y), színét és képét.
 */
public abstract class Piece {
    private final COLOR color;
    private final Image image;
    private boolean movedFlag = false;
    public boolean canJump = false;

    /**
     * Piece konstruktora.
     * @param x A bábu x koordinátája.
     * @param y A bábu y koordinátája.
     * @param color A bábu színe.
     * @param imgPath A bábu képének helye, amiből itt képet csinál.
     */
    public Piece(COLOR color, String imgPath) {
        try {
            this.image = ImageIO.read(new File(imgPath));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.color = color;
    }

    public void setMovedFlag() {movedFlag = true;}
    public boolean hasMoved() {return movedFlag;}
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
     * Ellenörzi, hogy a tervezett lépés szabályos-e.
     * @param targetX célpont x koordinátája.
     * @param targetY célpont y koordinátája.
     * @param board ezen a táblán.
     * @return Igaz, ha szabályos.
     */
    public abstract boolean isMoveValid(Coordinate delta, Piece target);

}
