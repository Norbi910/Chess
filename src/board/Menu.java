package board;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Ez a főmenűje az egész sakknak.
 * itt dönti el a játékos, hogy 1-vagy két személyes módban szeretne játszani.
 * Utána elindítja a következő menüt.
 */
public class Menu extends JFrame {
    public Menu(){
        super("Chess");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(450,400);

        JPanel top = new JPanel();
        JLabel title = new JLabel("Chess");
        title.setFont(new Font("Serif", Font.BOLD, 100));
        top.add(title);

        JPanel bottom = new JPanel();

        JButton Start2p = new JButton("Start 2P");
        Start2p.setSize(100,75);
        Start2p.setFont(new Font("Serif", Font.BOLD, 26));
        Start2p.addActionListener(new Start2PButtonActionListener());

        JButton Start1p = new JButton("Start 1P");
        Start1p.setSize(100,75);
        Start1p.setFont(new Font("Serif", Font.BOLD, 26));
        Start1p.addActionListener(new Start1PButtonActionListener());

        bottom.add(Start1p);
        bottom.add(Start2p);

        add(top, BorderLayout.NORTH);
        add(bottom, BorderLayout.SOUTH);


        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Ha 2 személyes módot választunk akkor ez a gomb indítja az új játék indító menüt 2 személyes módban.
     */
    private class Start2PButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            new NewGame(false);
            setVisible(false);
        }
    }

    /**
     * Ha 1 személyes módot választunk akkor ez a gomb indítja az új játék indító menüt 2 személyes módban.
     */
    private class Start1PButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            new NewGame(true);
            setVisible(false);
        }
    }

}
