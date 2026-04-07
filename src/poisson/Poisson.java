package poisson;

import contenu.PartieDeCorps;

/**
 * classe qui represente un poisson
 *
 * @author Sulyvan
 */
public class Poisson {
    /**
     * nom de l'espece
     */
    private String espece;
    /**
     * longueur du poisson
     */
    private double longueur;
    /**
     * poids du poisson
     */
    private double poids;
    /**
     * taille du poisson
     */
    private double taille;
    /**
     * pourcentage d'infestation du poisson
     */
    private Double infestation;
    /**
     * les parties du poisson étudié
     */
    private PartieDeCorps[] contenu;

    /**
     * Constructeur de la classe
     *
     * @param espece
     * @param longueur
     * @param poids
     * @param taille
     * @param infestation
     * @param contenu
     */
    public Poisson(String espece, double longueur, double poids, double taille, Double infestation, PartieDeCorps[] contenu) {
        /* 
        if (longueur < 0) {
            throw new IllegalArgumentException("La longueur ne peut pas être négative");
        }
        if (poids < 0) {
            throw new IllegalArgumentException("Le poids ne peut pas être négatif");
        }
        if (taille < 0) {
            throw new IllegalArgumentException("La taille ne peut pas être négative");
        }
        if (infestation != null && infestation < 0) {
            throw new IllegalArgumentException("L'infestation ne peut pas être négative");
        }
        */
        this.espece = espece;
        this.longueur = longueur;
        this.poids = poids;
        this.taille = taille;
        this.infestation = infestation;
        this.contenu = contenu;
    }

    /**
     * retourne si le poisson est contaminé ou non
     */
    public boolean isInfected(){
        return this.infestation>0;
    }

    /**
     * retourne les attributs sous forme d'un String
     */
    @Override
    public String toString() {
        return "Poisson{" +
                "espece='" + espece + '\'' +
                ", longueur=" + longueur +
                ", poids=" + poids +
                ", taille=" + taille +
                ", infestation=" + infestation +
                ", contenu=" + java.util.Arrays.toString(contenu) +
                '}';
    }

    public String getEspece() {
        return espece;
    }

    public void setEspece(String espece) {
        this.espece = espece;
    }

    public double getLongueur() {
        return longueur;
    }

    public void setLongueur(double longueur) {
        if (longueur < 0) {
            throw new IllegalArgumentException("La longueur ne peut pas être négative");
        }
        this.longueur = longueur;
    }

    public double getPoids() {
        return poids;
    }

    public void setPoids(double poids) {
        if (poids < 0) {
            throw new IllegalArgumentException("Le poids ne peut pas être négatif");
        }
        this.poids = poids;
    }

    public double getTaille() {
        return taille;
    }

    public void setTaille(double taille) {
        if (taille < 0) {
            throw new IllegalArgumentException("La taille ne peut pas être négative");
        }
        this.taille = taille;
    }

    public Double getInfestation() {
        return infestation;
    }

    public void setInfestation(Double infestation) {
        if (infestation != null && infestation < 0) {
            throw new IllegalArgumentException("L'infestation ne peut pas être négative");
        }
        this.infestation = infestation;
    }

    public PartieDeCorps[] getContenu() {
        return contenu;
    }

    public void setContenu(PartieDeCorps[] contenu) {
        this.contenu = contenu;
    }

    /**
     * Test de la classe
     * @param args
     */
    public static void main(String[] args) {
        // creation de l'objet poisson p1
        Poisson p1 = new Poisson(null, 0, 0, 0, 0.0, new PartieDeCorps[0]);
        // definition de l'espece de poisson
        p1.setEspece("Thon");
        // affichage console du poisson
        System.out.println(p1);
    }
}