package calcul;

import poisson.*;

/**
 * @author Sulyvan
 * @version 18/03
 * classe qui permet de faire une regression linéaire y = ax + b
 */

public class Regression{
    double a; // coefficient de la regression
    double b; // ordonnée à l'origine de la regression
    double sommeX;
    double sommeY;
    double sommeYX;
    double sommeXX;

    /**
     * trouver a et b a partir de la taille et l'infestation des poissons
     * constructeur de classe
     */
    public Regression() {
        sommeX=0.0;
        sommeY=0.0;
        sommeYX=0.0;
        sommeXX=0.0;
        
    }

    /**
     * permet d'effectuer la regression d'un champ par rapport a l'autre
     * @param e l'espece qui contiens les poissons 
     * @param champ1 
     * @param champ2
     */

    public void regress(Espece e, String champ1, String champ2) {
        e.getPopulation().forEach(poisson -> {
            sommeX += getValeur(poisson, champ1);
            sommeY += getValeur(poisson, champ2);
            sommeYX += getValeur(poisson, champ1) * getValeur(poisson, champ2);
            sommeXX += getValeur(poisson, champ1) * getValeur(poisson, champ1);
        });
        a = (e.getQuantite() * sommeYX - sommeX * sommeY) / (e.getQuantite() * sommeXX - sommeX * sommeX);
        b = (sommeY - a * sommeX) / e.getQuantite();
    }

    /**
     * fait correspondre un String a son attribut dans poisson
     * @param poisson
     * @param champ
     */
    private double getValeur(Poisson poisson, String champ) {
        switch(champ.toLowerCase()) {
            case "longueur": return poisson.getLongueur();
            case "poids": return poisson.getPoids();
            case "taille": return poisson.getTaille();
            case "infestation": return poisson.getInfestation() != null ? poisson.getInfestation() : 0.0;
            default: throw new IllegalArgumentException("Champ inconnu: " + champ);
        }
    }

    /**
     * calcule l'infestation en fonction de la taille
     * @param taille
     * @return infestation
     */
    double f(double x){
        return a * x + b;
    }

    @Override
    public String toString() {
        return "y = " + a + "x + " + b;
    }

    public static void main(String[] args) {
        Espece e = new Espece("nemo");
        e.add(new Poisson(e.getNom(), 1, 1, 1, 2.0, null));
        e.add(new Poisson(e.getNom(), 1, 1, 2, 4.0, null));
        Regression r = new Regression();
        r.regress(e, "taille", "infestation"); // calcule a et b sur une espece avec au moins un poisson
        System.out.println(r); // affiche l'equation y = ax + b
        System.out.println(r.f(3)); // donne le resulatat de a *3 +b
    }
}