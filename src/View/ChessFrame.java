package View;

import GameLogic.Board;
import GameLogic.Logic;
import GameLogic.Player;
import Util.COLOR;
import Util.FENString;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *Ez a kerete magának a játéknak.
 *Itt hozzuk létre és tároljuk a Panelt amiben fut a játék.
 */
public class ChessFrame extends JFrame {
    public static final int CELL_SIZE = 96;
    private static Board board = null;

    /**
     * Ez a ChessFrame konstrukora.
     * @param onePlayer megadja hogy, egy-, vagy kétjátékos módban indítjuk a játékot.
     * @param fs a játékállás FEN kódja, ez tárolja a kezdő játékállást.
     */
    public ChessFrame(boolean onePlayer, FENString fs) {
        super("Chess");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        int offsetX = 16;
        int offsetY = 70;
        setBounds(offsetX, offsetY, 8 * CELL_SIZE + offsetX, 8 * CELL_SIZE + offsetY);
        setResizable(false);
        setLocationRelativeTo(null);

        board = fs.FENToBoard();
        Logic logic = new Logic(onePlayer, board, this);

        ChessBoardPanel panel = new ChessBoardPanel(board);
        add(panel, BorderLayout.CENTER);
        JPanel bottom = new JPanel();
        nextPlayerLabel label = new nextPlayerLabel();
        bottom.add(label, BorderLayout.WEST);
        JButton save = new JButton("Save");
        save.addActionListener(new SaveButtonActionListener());
        bottom.add(save, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);
        setVisible(true);
    }
    /**
     * Másodlagos konstruktor.
     * Mivel ez nem kap FENStringet paraméterként ezért alapállásba állítja.
     *@param onePlayer megadja hogy, egy-, vagy kétjátékos módban indítjuk a játékot.
     */
    public ChessFrame(boolean onePlayer){
        this(onePlayer, new FENString("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq"));
    }

    public void gameOver(COLOR winner) {
        new EndScreen(winner);
        setVisible(false);
    }

    /**
     * Ebben a panelben írjuk ki a képernyőre, éppen melyik játékos van soron.
     */
    private static class nextPlayerLabel extends JPanel {
        public nextPlayerLabel() {
            setPreferredSize(new Dimension(200, 25));
        }
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            //The Whole Graphics2D part is used for the string to get centered
            Graphics2D g2d = (Graphics2D) g;
            g2d.setFont(new Font("Serif", Font.BOLD, 20));
            FontMetrics fontMetrics = g2d.getFontMetrics();
            String playerTurn = (board.getCurrentPlayer() == COLOR.WHITE) ? "White" : "Black";
            playerTurn += "'s Turn!";
            int x = (getWidth() - fontMetrics.stringWidth(playerTurn) ) / 2;
            int y = (getHeight() + fontMetrics.getHeight()) /2;
            g2d.drawString(playerTurn,x + 30,y-5);
        }
    }

    /**
     * Ez a gomb segítségével tudjuk elmenteni a jelenlegi játékállást.
     */
    private static class SaveButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            FENString fenString = new FENString(board);
            fenString.save("savefile.ser");
        }
    }
}