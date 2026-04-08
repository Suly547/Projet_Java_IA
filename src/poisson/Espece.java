package poisson;

import java.util.ArrayList;

/**
 * Classe espece qui regroupe les donnees de tous les poissons de la même espece
 * et fait la moyenne de leurs attributs
 *
 * @author Sulyvan, Maxence
 * @version 17/03
 *
 */
public class Espece {

    /**
     * nom de l'espece
     */
    private String nom;
    /**
     * nombre d'individus dans cette espece
     */
    private int quantite;
    /**
     * la liste des individus de l'espece
     */
    private ArrayList<Poisson> population;
    /**
     * longueur moyenne de l'espece
     */
    private double longueur;
    /**
     * poids moyen de l'espece
     */
    private double poids;
    /**
     * taille moyenne de l'espece
     */
    private double taille;
    /**
     * pourcentage d'infestation moyen de l'espece
     */
    private Double abondance;
    /**
     * pourcentage de poisson infesté
     */
    private double prevalence;
    /**
     * nombre de vers en moyenne par poisson infecté
     */
    private double intensite;

    /**
     * constructeur de classe
     *
     * @param nom de l'espece
     */
    public Espece(String nom) {
        this.nom = nom;
        this.quantite = 0;
        this.population = new ArrayList<>();
        this.longueur = 0.0;
        this.poids = 0.0;
        this.taille = 0.0;
        this.prevalence = 0.0;
        this.abondance = 0.0;
        this.intensite = 0.0;
    }

    /**
     * @param p l'objet poisson a ajouter a la liste
     */
    public void add(Poisson p) {
        population.add(p);
        this.quantite++;
    }

    /**
     * calcul des attributs de l'espece a partir de la population de poissons
     *
     * @author Sulyvan
     *
     */
    public void calc() {
        int nbInfecte = 0;
        quantite = population.size();
        for (Poisson p : population) {
            longueur += p.getLongueur();
            poids += p.getPoids();
            taille += p.getTaille();
            abondance += p.getInfestation();
            if (p.isInfected()) {
                nbInfecte++;
            }
        }
        longueur /= quantite;
        poids /= quantite;
        taille /= quantite;
        prevalence = (double)nbInfecte/quantite;
        intensite = abondance/(double)nbInfecte;
        abondance /= quantite;
    }

    /**
     * affichage des valeurs des attributs dans le terminal
     */
    @Override
    public String toString() {
        return "espece{"
                + "nom='" + nom + '\''
                + ", quantite=" + quantite
                + ", longueur=" + longueur
                + ", poids=" + poids
                + ", taille=" + taille
                + ", infestation=" + abondance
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

    public double getPrevalence() {
        return prevalence;
    }

    public Double getAbondance() {
        return abondance;
    }

    public double getIntensite() {
        return intensite;
    }

    public void setQuantite(int quantite) {
    this.quantite = quantite;
}

public void setLongueur(double longueur) {
    this.longueur = longueur;
}

public void setPoids(double poids) {
    this.poids = poids;
}

public void setTaille(double taille) {
    this.taille = taille;
}

public void setPrevalence(double prevalence) {
    this.prevalence = prevalence;
}

public void setAbondance(double abondance) {
    this.abondance = abondance;
}

public void setIntensite(double intensite) {
    this.intensite = intensite;
}

    public static void main(String[] args) {
        //ajout de 5 poissons dans l'espece puis calcul et affichage des attributs
        Espece e = new Espece("truite");
        e.add(new Poisson("truite", 10.0, 1, 0.5, 10.0, null));
        e.add(new Poisson("truite", 12.0, 1.2, 0.6, 20.0, null));
        e.add(new Poisson("truite", 8.0, 0.8, 0.4, 0.0, null));
        e.add(new Poisson("truite", 15.0, 1.5, 0.7, 100.0, null));
        e.add(new Poisson("truite", 9.0, 0.9, 0.45, 50.0, null));
        // calcul des attributs de la classe espece avec les donnees des poissons de l'espece
        e.calc();
        // affichage
        System.out.println(e);
    }
}
