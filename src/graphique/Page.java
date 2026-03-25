package graphique;

import java.awt.*;
import javax.swing.*;
import poisson.Espece;

/**
 * permet de creer une fenetre
 * @author navyluS
 * @version 18/03
 */
public class Page extends JFrame{

    Dimension screenSize = new Dimension(Toolkit.getDefaultToolkit().getScreenSize());

    /**
     * constructeur de classe
     * @param height en pixel de la page
     * @param width en pixel de la page
     * @param name nom de la fenêtre
     */
    
    public Page(int height, int width, String name) {
        if (height < 0 || height > screenSize.height) {
            throw new IllegalArgumentException("La hauteur ne peut pas être négative ou superieure a celle de l'écran");
        }
        if (width < 0 || width > screenSize.width) {
            throw new IllegalArgumentException("La largeur ne peut pas être négative ou superieure a celle de l'écran");
        }
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        this.setTitle(name);
        this.setSize(width,height);
        this.setLocationRelativeTo(null); // met la fenetre au milieu de l'ecran || this.setLocation((screenSize.width-width)/2,(screenSize.height-height)/2);
        //this.setExtendedState(JFrame.MAXIMIZED_BOTH); // ca met en plein ecran
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        //this.setResizable(false); // si on veut que la taille de la page bouge pas
        this.setLayout(null);
        this.setVisible(true);
    }

    /**
     * ajoute le label sur la page
     * @param texte
     * @param x position
     * @param y position
     */
    public void addLabel(String texte, int x, int y,int hauteur, int largeur) {
        if (texte == null || texte.isEmpty()) {
            throw new IllegalArgumentException("Le texte ne peut pas être vide");
        }
        if (x < 0) {
            throw new IllegalArgumentException("La position x ne peut pas être négative");
        }
        if (y < 0) {
            throw new IllegalArgumentException("La position y ne peut pas être négative");
        }
        if (hauteur < 0) {
            throw new IllegalArgumentException("La hauteur ne peut pas être négative");
        }
        if (largeur < 0) {
            throw new IllegalArgumentException("La largeur ne peut pas être négative");
        }
        Label l = new Label(texte);
        l.setBounds(x, y, largeur, hauteur);
        this.add(l);
        this.revalidate();
        this.repaint();
    }

    /**
     * affiche les valeurs des attributs d'une espece
     * @param e l'espece
     */

    /*
    POUR LA PROCHAINE FOIS
    essayer de faire ca avec des coordonnées pour afficher plusieurs especes sur une meme page
    MEME fonction mais pour aficher des graphiques ! 
    
    */
    public void afficheEspece(Espece e){
        this.setSize(220,280);
        this.setLocationRelativeTo(null);
        //affiche les champs
        this.addLabel(e.getNom(), 60, 0, 30, 100);
        this.addLabel("Quantite", 20, 30, 30, 100);
        this.addLabel("longueur", 20, 60, 30, 100);
        this.addLabel("poids", 20, 90, 30, 100);
        this.addLabel("taille", 20, 120, 30, 100);
        this.addLabel("abondance", 20, 150, 30, 100);
        this.addLabel("prevalence", 20, 180, 30, 100);
        this.addLabel("intensite", 20, 210, 30, 100);

        //affiche les valeurs
        this.addLabel(Integer.toString(e.getQuantite()), 120, 30, 30, 100);
        this.addLabel(Double.toString(e.getLongueur()), 120, 60, 30, 100);
        this.addLabel(Double.toString(e.getPoids()), 120, 90, 30, 100);
        this.addLabel(Double.toString(e.getTaille()), 120, 120, 30, 100);
        this.addLabel(Double.toString(e.getAbondance()), 120, 150, 30, 100);
        this.addLabel(Double.toString(e.getPrevalence()), 120, 180, 30, 100);
        this.addLabel(Double.toString(e.getIntensite()), 120, 210, 30, 100);

        //graphique a base d'un "rect()" pour le contour, label() pour les coordonnées et ordonnées, des points "oval()" pour chaque valeur

    }


    /**
     * test de classe, affiche une page avec un titre
     * @param args
     */
    public static void main(String[] args) {
        Espece e = new Espece("Steve");
        Page p = new Page(1000, 1000, "Steve");
        p.afficheEspece(e);
    }
}