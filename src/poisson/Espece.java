package poisson;

import java.util.ArrayList;

public class Espece {

    private String nom;
    private int quantite;
    private ArrayList<Poisson> population;
    private double longueur;
    private double poids;
    private double taille;
    private Double infestation;

    /**
     * constructeur de classe
     * @param nom de l'espece
     */
    public Espece(String nom) {
        this.nom = nom;
        this.quantite = 0;
        this.population = new ArrayList<>();
        this.longueur = 0.0;
        this.poids = 0.0;
        this.taille = 0.0;
        this.infestation = 0.0;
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
        Espece e = new Espece("truite");
        e.add(new Poisson("truite", 10.0, 1, 0.5, 10.0, null));
        e.add(new Poisson("truite", 12.0, 1.2, 0.6, 20.0, null));
        e.add(new Poisson("truite", 8.0, 0.8, 0.4, 1.0, null));
        e.add(new Poisson("truite", 15.0, 1.5, 0.7, 100.0, null));
        e.add(new Poisson("truite", 9.0, 0.9, 0.45, 50.0, null));
        e.calc();
        System.out.println(e);
    }
}