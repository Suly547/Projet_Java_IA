package calcul;

import poisson.Espece;
import poisson.Poisson;

/**
 * @author Sulyvan
 * @version 18/03
 * classe qui permet de faire une regression linéaire y = ax + b
 * y l'infestation par rapport a x la taille du poisson
 */

public class Regression{
    double a; // coefficient de la regression
    double b; // ordonnée à l'origine de la regression
    double sommeTailleInfestation = 0.0; // somme des produits taille * infestation
    double sommeTailleCarree = 0.0; // somme des carrés des tailles
    double sommeTaille = 0.0; // somme des tailles
    double sommeInfestation = 0.0; // somme des infestations

    /**
     * trouver a et b a partir de la taille et l'infestation des poissons
     * constructeur de classe
     */
    public Regression(Espece e) {
        if (e.getQuantite()<=0) {
            throw new IllegalArgumentException("La quantité de poissons doit être positive");
        }
        e.getPopulation().forEach(poisson -> {
            if (poisson.getTaille() != 0.0 && poisson.getInfestation() != 0.0) {
                sommeTaille += poisson.getTaille();
                sommeInfestation += poisson.getInfestation();
                sommeTailleInfestation += poisson.getTaille() * poisson.getInfestation();
                sommeTailleCarree += poisson.getTaille() * poisson.getTaille();
            }
        });
        a = (e.getQuantite() * sommeTailleInfestation - sommeTaille * sommeInfestation) / (e.getQuantite() * sommeTailleCarree - sommeTaille * sommeTaille);
        b = (sommeInfestation - a * sommeTaille) / e.getQuantite();
    }

    /**
     * calcule l'infestation en fonction de la taille
     * @param taille
     * @return infestation
     */
    double calc(double taille){
        if (taille < 0) {
            throw new IllegalArgumentException("La taille ne peut pas être négative");
        }
        return a * taille + b;
    }

    @Override
    public String toString() {
        return "y = " + a + "x + " + b;
    }

    public static void main(String[] args) {
        Espece e = new Espece("Tilápia");
        e.add(new Poisson(null, 0, 0, 10, 2.0, null));
        e.add(new Poisson(null, 0, 0, 20, 4.0, null));
        e.add(new Poisson(null, 0, 0, 30, 7.0, null));
        e.add(new Poisson(null, 0, 0, 40, 11.0, null));
        e.add(new Poisson(null, 0, 0, 50, 16.0, null));
        Regression r = new Regression(e); // calcule a et b sur une espece avec au moins un poisson
        System.out.println(r); // affiche l'equation y = ax + b
        System.out.println(r.calc(50)); // donne le resulatat de a *50 +b
    }
}