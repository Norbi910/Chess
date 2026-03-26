package View;

import javax.swing.*;
import java.awt.*;

/**
 * Ez a nyertél képernyő
 */
public class EndScreen extends JFrame{
    /**
     * EndScreen konstruktora
     * @param winner megadja melyik szín nyert
     */
     public EndScreen(Util.COLOR winner){
         super("Chess");
         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         setResizable(false);
         setSize(450,400);
         JLabel win;
         if (winner != null){
             win = new JLabel(winner + " WINS");
         } else {
             win = new JLabel("DRAW");
         }
         win.setFont(new Font("Serif", Font.BOLD, 60));
         win.setHorizontalAlignment(JLabel.CENTER);
         add(win, BorderLayout.CENTER);


         JButton exit = new JButton("EXIT");
         exit.addActionListener(e -> System.exit(0));
         exit.setSize(100,75);
         exit.setFont(new Font("Serif", Font.BOLD, 26));
         add(exit, BorderLayout.SOUTH);
         setLocationRelativeTo(null);
         setVisible(true);
     }
}
