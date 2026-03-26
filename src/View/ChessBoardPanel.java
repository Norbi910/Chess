package View;

import Util.Coordinate;
import Util.FENString;
import GameLogic.*;
import Pieces.Piece;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

/**
 * @class ChessBoardPanel
 */
public class ChessBoardPanel extends JPanel {

    private final Board board;

    public ChessBoardPanel(Board board) {
        this.board = board;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawChessBoard(g);
        drawPieces(g);
    }

    /**
     * Megrajzolja a sakktáblát a képernyőre.
     * @param g Graphics elem
     */
    private void drawChessBoard(Graphics g) {
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                boolean isLightSquare = (x + y) % 2 == 0;
                g.setColor((isLightSquare) ? new Color(255, 228, 196) : new Color(160, 82, 45));
                g.fillRect(x * ChessFrame.CELL_SIZE, y * ChessFrame.CELL_SIZE, ChessFrame.CELL_SIZE, ChessFrame.CELL_SIZE);
            }
        }
    }

    /**
     * Kirajzolja a táblára a sakkbábúkat.
     * @param g Graphics eleme.
     */
    private void drawPieces(Graphics g) {
        for (int x = 0; x < 8; ++x) {
            for (int y = 0; y < 8; ++y) {
                Piece piece = board.getPieceAt(new Coordinate(x, y));
                if (piece == null) continue;

                ChessComponent component = new ChessComponent(x, y, piece.getImage());
                add(component);
                component.draw(g);
            }
        }
    }

}
