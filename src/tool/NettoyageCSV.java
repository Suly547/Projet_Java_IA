package tool;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
* classe qui permet de nettoyer les tableaux faient à partir de csv
@author Maxence
 */
public class NettoyageCSV {

    /** 
    * tableau du csv
    */
    private List<List<String>> lines;

    /**
     * @param lines tableau du csv
     */
    public NettoyageCSV(List<List<String>> lines) {
        this.lines = lines;
    }


    /**
     * renvoie index de la colonne
     */
    public int indexColonne(String nom) {
        return lines.get(0).indexOf(nom);
    }

    /**
     * indique si la valeur est manquante : -1, vide ou non-numérique.
     */
    public boolean estManquante(String valeur) {
        if (valeur == null || valeur.trim().isEmpty()) return true;
        try {
            return Double.parseDouble(valeur.trim()) < 0;
        } catch (NumberFormatException e) {
            return true;
        }
    }

    /**
     * Retourne la liste des valeurs valides d'une colonne
     */
    public List<Double> valeursValides(int indexCol) {
        List<Double> valeurs = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            String v = lines.get(i).get(indexCol);
            if (!estManquante(v)) {
                valeurs.add(Double.parseDouble(v.trim()));
            }
        }
        return valeurs;
    }

   
    /**
        retire les valeurs aberrantes Écart interquartile (= boite à moustache)
     * @param nomColonne nom de la colonne
     */
    public void retirerAberrantesIQR(String nomColonne) {

        double k = 1.5;

        int idx = indexColonne(nomColonne);
        if (idx == -1) {
            return;
        }

        List<Double> valides = valeursValides(idx);

        /* 
        if (valides.size() < 4) {
            return;
        }
        */

        Collections.sort(valides);
        double q1  = quantile(valides, 0.25);
        double q3  = quantile(valides, 0.75);
        double iqr = q3 - q1;

        double borneInf = q1 - k * iqr;
        double borneSup = q3 + k * iqr;

       
        for (int i = 1; i < lines.size(); i++) {
            String v = lines.get(i).get(idx);
            if (!(estManquante(v))) {
            double val = Double.parseDouble(v.trim());
            if (val < borneInf || val > borneSup) {
                lines.get(i).set(idx, "-1");
              
            }
        }
        }

    }

    /**
     * calcule quantile
     */
    private double quantile(List<Double> sorted, double p) {
        int n = sorted.size();
        double h = p * (n - 1);           // position fractionnaire (0-indexée)
        int lo  = (int) Math.floor(h);
        int hi  = Math.min(lo + 1, n - 1);
        double frac = h - lo;
        return sorted.get(lo) * (1 - frac) + sorted.get(hi) * frac;
    }

    
    /** 
     * les valeurs manquantes sont remplacer par la moyenne
     * @param nomColonne nom de la colonne
    */
    public void completerParMoyenne(String nomColonne) {

        int idx = indexColonne(nomColonne);
        if (idx == -1) {
            return;
        }

        List<Double> valides = valeursValides(idx);
        if (valides.isEmpty()) {
            return;
        }

        double moyenne = valides.stream().mapToDouble(Double::doubleValue).average().orElse(0);
       

        for (int i = 1; i < lines.size(); i++) {
            if (estManquante(lines.get(i).get(idx))) {
                lines.get(i).set(idx, String.valueOf(moyenne));
          
            }
        }
    }


    /////////////////////////////////
    ///     Pour Population      ///
    /// ///////////////////////////


    private List<Double> valeursValides(List<String> valeurs) {
        List<Double> res = new ArrayList<>();
        for (String v : valeurs) {
            if (!estManquante(v)) res.add(Double.parseDouble(v.trim()));
        }
        return res;
    }
     
    /**
        retire les valeurs aberrantes Écart interquartile (= boite à moustache) MAIS pour un tableau de valeur (on va l'utiliser dans readCSVpopulation)
     * @param valeurs tableau de valeur
     */
    public void retirerAberrantesIQR(List<String> valeurs) {
        List<Double> valides = valeursValides(valeurs);
        if (valides.size() < 4) return;
 
        Collections.sort(valides);
        double q1 = quantile(valides, 0.25);
        double q3 = quantile(valides, 0.75);
        double bi = q1 - 1.5 * (q3 - q1);
        double bs = q3 + 1.5 * (q3 - q1);
 
        for (int i = 0; i < valeurs.size(); i++) {
            if (!estManquante(valeurs.get(i))) {
                double val = Double.parseDouble(valeurs.get(i).trim());
                if (val < bi || val > bs) valeurs.set(i, "-1");
            }
        }
    }
 
    /** 
     * les valeurs manquantes sont remplacer par la moyenne
     * @param valeurs tableau de valeur
    */
    public void completerParMoyenne(List<String> valeurs) {
        List<Double> valides = valeursValides(valeurs);
        if (valides.isEmpty()) return;
 
        double moyenne = valides.stream().mapToDouble(Double::doubleValue).average().orElse(0);
 
        for (int i = 0; i < valeurs.size(); i++) {
            if (estManquante(valeurs.get(i))) valeurs.set(i, String.valueOf(moyenne));
        }
    }
}



