package board;

import javax.swing.*;
import java.awt.*;

/**
 * Ez a class felelős a sakkbábuk kirajzolásáért a képernyőre
 */
public class ChessComponent extends JComponent {
    private final int x,y;
    private final Image image;

    /**
     * ChessComponent konstruktora
     * @param x a kiírni kívánt bábu x pozíciója.
     * @param y a kiírni kívánt bábu y pozíciója.
     * @param image a kiírni kívánt bábu képe.
     */
    public ChessComponent(int x, int y, Image image) {
        this.x = x;
        this.y = y;
        this.image = image;
    }

    /**
     * Kirajzolja a képernyőre a konstruktorban megadott bábut.
     * @param g Graphics elem.
     */
    public void draw(Graphics g) {
        g.drawImage(image,x* ChessFrame.CELL_SIZE,y* ChessFrame.CELL_SIZE, ChessFrame.CELL_SIZE, ChessFrame.CELL_SIZE,this);
    }

}

