package contenu;

/**
 * 
 * PartieDeCorps est la classe répresentant une partie du corps d'un poisson
 * @version 11/03
 * 
 */

public class PartieDeCorps {

    /**
     * Nom de la partie du corps
     */
    String nom;

    /**
     * Le taux d'infection de la partie du corps
     */
    double tauxInfection;

    /**
     * le poids de la partie du corps
     */
    double poids;

    /**
     * 
     * @param nom nom de la partie 
     * @param tauxInfection taux d'infection de la partie
     * @param poids le poids de la partie
     */
    public PartieDeCorps(String nom, double tauxInfection, double poids) {

        this.nom = nom;
        this.tauxInfection = tauxInfection;
        this.poids = poids;

    }
}
