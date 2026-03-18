package graphique;

import java.awt.Color;
import javax.swing.*;

/**
 * permet de creer une fenetre
 * @author navyluS
 * @version 18/03
 */
public class Page extends JFrame{

    /**
     * constructeur de classe
     * @param height en pixel de la page
     * @param width en pixel de la page
     */
    
    public Page(int height, int width) {
        if (height < 0) {
            throw new IllegalArgumentException("La hauteur ne peut pas être négative");
        }
        if (width < 0) {
            throw new IllegalArgumentException("La largeur ne peut pas être négative");
        }
        setSize(width, height);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setVisible(true);
        setTitle("SAE LOO & IA");
    }

    /**
     * test de classe, affiche une page avec un titre
     * @param args
     */
    public static void main(String[] args) {
        Page p = new Page(1000, 1000);
        JLabel l1 = new JLabel("under constrution");
        l1.setBounds(200,50, 600, 50);
        l1.setForeground(Color.black);
        l1.setFont(l1.getFont().deriveFont(30.0f));
        p.add(l1);
        p.paint(p.getGraphics());
    }
}
