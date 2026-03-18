package graphique;

import javax.swing.JFrame;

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
        super("Anisakis poissons");
        setSize(width, height);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    /**
     * test de classe
     * @param args
     */
    public static void main(String[] args) {
        Page p = new Page(1000, 1000);
    }
}
