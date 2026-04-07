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
    private String nom;

    /**
     * Nombre de parasite
     */
    private int nbreParasite;



    /**
     * 
     * @param nom nom de la partie 
     * @param nbreParasite nombre de parasite
     */
    public PartieDeCorps(String nom, int nbreParasite) {
        if (nbreParasite < 0) {
            throw new IllegalArgumentException("Le nombre de parasites ne peut pas être négatif");
        }
        this.nom = nom;
        this.nbreParasite = nbreParasite;

    }


    /**
     * retourne le nom de la partie
     * 
     * @return nom
     */
    public String getName() {
        return this.nom;
    }

    /**
     * change le nom
     * 
     * @param nom
     */
    public void setName(String nom) {
        this.nom = nom;
    }


    /**
     * retourne le nombre de parasite
     * @return nombre de parasite
     */
    public int getNbreParasite() {
        return nbreParasite;
    }

    /**
     * change le nbre de parasite
     * @param nbreParasite
     */
    public void setNbreParasite(int nbreParasite) {
        if (nbreParasite < 0) {
            throw new IllegalArgumentException("Le nombre de parasites ne peut pas être négatif");
        }
        this.nbreParasite = nbreParasite;
    }

    @Override
    public String toString() {
        return getName() + " : " + getNbreParasite();
    }

    public static void main(String[] args) {
        // intanciation de la classe
        PartieDeCorps pdc = new PartieDeCorps("cerveau", -500);
        // affichage des attributs
        System.out.println(pdc.nbreParasite);
        System.out.println(pdc.nom);
    }
}