package poisson;

import contenu.PartieDeCorps;

/**
 * classe qui represente un poisson
 *
 * @author Sulyvan
 */
public class Poisson {

    private String espece;
    private double longueur;
    private double poids;
    private double taille;
    private Double infestation;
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
        this.longueur = longueur;
    }

    public double getPoids() {
        return poids;
    }

    public void setPoids(double poids) {
        this.poids = poids;
    }

    public double getTaille() {
        return taille;
    }

    public void setTaille(double taille) {
        this.taille = taille;
    }

    public Double getInfestation() {
        return infestation;
    }

    public void setInfestation(Double infestation) {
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
        Poisson p1 = new Poisson(null, 0, 0, 0, null, null);
        // definition de l'espece de poisson
        p1.setEspece("Thon");
        // affichage console du poisson
        System.out.println(p1);
    }
}