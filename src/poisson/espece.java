package poisson;

import java.util.ArrayList;

public class espece {

    private String nom;
    private int quantite;
    private ArrayList<Poisson> population = new ArrayList<>();
    private double longueur;
    private double poids;
    private double taille;
    private Double infestation;

    /**
     * constructeur de classe
     * @param nom de l'espece
     */
    public espece(String nom) {
        this.nom = nom;
    }

    /** 
     * @param p l'objet poisson a ajouter a la liste
     */
    public void add(Poisson p) {
        population.add(p);
    }

    /**
     * calcul des attributs de l'espece a partir de la population de poissons
     * @author Sulyvan
     * 
     */
    public void calc() {
        quantite = population.size();
        for (Poisson p : population) {
            longueur += p.getLongueur();
            poids += p.getPoids();
            taille += p.getTaille();
            infestation += p.getInfestation();
        }
        longueur /= quantite;
        poids /= quantite;
        taille /= quantite;
        infestation /= quantite;
    }

    @Override
    public String toString() {
        return "espece{"
                + "nom='" + nom + '\''
                + ", quantite=" + quantite
                + ", longueur=" + longueur
                + ", poids=" + poids
                + ", taille=" + taille
                + ", infestation=" + infestation
                + '}';
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getQuantite() {
        return quantite;
    }

    public ArrayList<Poisson> getPopulation() {
        return population;
    }

    public void setPopulation(ArrayList<Poisson> population) {
        this.population = population;
    }

    public double getLongueur() {
        return longueur;
    }

    public double getPoids() {
        return poids;
    }

    public double getTaille() {
        return taille;
    }

    public Double getInfestation() {
        return infestation;
    }

    public static void main(String[] args) {
        //ajout de 5 poissons dans l'espece puis calcul et affichage des attributs
        espece e = new espece("truite");
        e.add(new Poisson("truite", 10, 1, 0.5, 10, null));
        e.add(new Poisson("truite", 12, 1.2, 0.6, 20, null));
        e.add(new Poisson("truite", 8, 0.8, 0.4, 0, null));
        e.add(new Poisson("truite", 15, 1.5, 0.7, 100, null));
        e.add(new Poisson("truite", 9, 0.9, 0.45, 50, null));
        e.calc();
        System.out.println(e);
    }

}
