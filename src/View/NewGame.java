package View;

import Util.FENString;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;


/**
 * Ebben a menűben lehet betölteni a korábban elmentett játékállást.
 */
public class NewGame extends JFrame {
    private final boolean onePlayer;

    /**
     * NewGame konstruktora.
     * @param onePlayer ez a paraméter dönti el a játék egy vagy két személyes módban indul.
     */
    public NewGame(boolean onePlayer) {
        super("Chess");
        this.onePlayer = onePlayer;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(450,400);
        JLabel gameType = new JLabel("New Game?");
        gameType.setHorizontalAlignment(JLabel.CENTER);
        gameType.setFont(new Font("Serif", Font.BOLD, 60));
        add(gameType, BorderLayout.CENTER);

        JPanel bot = new JPanel();
        JButton newGame = new JButton("New Game");
        newGame.setFont(new Font("Serif", Font.BOLD, 26));
        newGame.setSize(200,120);
        newGame.addActionListener(new newGameButtonActionListener());
        bot.add(newGame);
        JButton load = new JButton("Load");
        load.addActionListener(new LoadButtonActionListener());
        load.setFont(new Font("Serif", Font.BOLD, 26));
        load.setSize(200,120);
        bot.add(load);
        add(bot, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
        setVisible(true);

    }
    /**
     * Ez a Gomb megnyomásával tudjuk betölteni a korábban mentett játékot.
     * Majd ezután elindítja a játékot a betöltött játékállásból.
     */
    private class LoadButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            File saveFile = new File("savefile.ser");
            if(!saveFile.exists()) {
                try {
                    saveFile.createNewFile();
                } catch (IOException x) {
                    throw new RuntimeException(x);
                }
            }
            FENString fenString = FENString.load(saveFile);

            new ChessFrame(onePlayer, fenString);
            setVisible(false);
        }
    }
    /**
     *Ez a Gomb megnyomásával elindítjuk a játékot alap játékállásban.
     */
    private class newGameButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            new ChessFrame(onePlayer);
            setVisible(false);
        }
    }
}
