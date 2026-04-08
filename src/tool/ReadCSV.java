package tool;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import exceptions.*;
import poisson.*;

/**
 *
 * Classe ReadCSV va nous permettre de créer un tableau à partir d'un csv
 * une Espece à partir de fichier CSV
 *
 * @author Maxence
 * @version 25/03
 *  
 */
public class ReadCSV {

    /*
    emplacement du fichier
    exemple : "main/Data/campagne/mackerel.97442.csv";
     */
    private String file;

    /*
    le separateur utilisé dans le fichier csv
    exemple : ";" ou ","
     */
    private String separateur;

    /*
    tableau de tableau String
     */
    List<List<String>> lines;

    /*
    classe pour lire ligne par ligne les documents
     */
    BufferedReader reader = null;

    // methode pour lire un csv et sortir un array list
    // BufferedReader
    // exceptions
    public String getFile() {
        return file;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public String getSeparateur() {
        return separateur;
    }

    public void setSeparateur(String separateur) {
        this.separateur = separateur;
    }

    public List<List<String>> getLines() {
        return lines;
    }

    public void setLines(List<List<String>> lines) {
        this.lines = lines;
    }

    public BufferedReader getReader() {
        return reader;
    }

    public void setReader(BufferedReader reader) {
        this.reader = reader;
    }

    /**
     *
     * @param file emplacement et nom du fichier
     * @param separateur le separateur utilisé dans le csv
     *
     */
    public ReadCSV(String file, String separateur) {
        this.file = file;
        this.separateur = separateur;
        this.lines = new ArrayList<>();

    }


    /**
     * Convertis le .csv en double tableau
     */
    public void Read() throws ExceptionCSVDonneesManquantes, IOException {
        String line;

        try {
            reader = new BufferedReader(new FileReader(file));
            line = reader.readLine();

            //si le ficher n'a pas de 1ère ligne
            if (line == null) {
                throw new ExceptionCSVDonneesManquantes();
            }

            String[] header = line.split(separateur, -1);
            int nbColonnes = header.length;

            while (line != null) {

                String[] row = line.split(separateur, -1);

                //si il manque des colonnes, on considère la ligne invalide
                if (row.length == nbColonnes) {

                    //verification des données
                    for(int i = 0; i < nbColonnes; i++) {
                        
                        //vide
                        if (row[i].equals("")) {
                            row[i] = "-1";
                            
                        }
 
                        //point
                        String cellule = row[i].trim().replace(",", ".");
 
                        //negative
                        try {
                            double val = Double.parseDouble(cellule);
                            
                            if (val < 0) {
                                row[i] = "-1";
                            } else {
                                row[i] = cellule;
                            }

                        } catch (NumberFormatException e) {
                            //pas numérique
                            row[i] = cellule;
                        }
                    

                    }

                    lines.add(Arrays.asList(row)); //on stock la ligne dans le double tableau
                }
            

                line = reader.readLine();

        }
            

        }finally {
           
            //on met reader.close() ici, comme ça meme si on a une erreur, on fermera reader
            reader.close();

        } 

    }

    /**
     * affiche dans la console les 1ers éléments de la liste de liste
     *
     * @param n c'est le nombre de 1ères lignes affichés
     */
    public void Head(int n) {

        if(n > lines.size()) {
            System.out.println("Erreur, index en dehors du tableau");
            return;
        }

        for (int i = 0; i < n; i++) {

            System.out.println(lines.get(i));
        }

    }

    /** supprime la colonne qui a le meme nom que le parametre
     * @param nom c'est le nom de la colonne qu'on souhaite suppr
     */
    public void SupprColonne(String nom) {

    // !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    // !!!faire erreur si colonne introuvable!!!
    // !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!


    int i = lines.get(0).indexOf(nom); //on trouve l'index de la colonne à suppr

    if(i == -1) {
        System.out.println("Colonne introuvable");
        return;
    }

    // on crée un nouveau tableau qui remplacera l'ancien
    List<List<String>> newLines = new ArrayList<>();

    for (List<String> line : lines) {

        List<String> newLine = new ArrayList<>(line); //on récupère une ligne 

        newLine.remove(i); //on enleve la valeur indésirable de la ligne

        newLines.add(newLine); // on rajoute la ligne modifé dans le nouveau tableau

    }

    this.lines = newLines;

    }  

    /**
     * 
     * change le nom le nom d'un parametre dans le tableau
     * 
     * @param oldNom ancien nom
     * @param newNom nouveau nom
     */
    public void RenommerColonne(String oldNom, String newNom) {

        int i = lines.get(0).indexOf(oldNom); //on trouve l'index de la colonne à modifié

        //on prend la 1ère ligne 
        // on change le nom où il y a l'index
        lines.get(0).set(i, newNom); 


    }

    /**
     * 
     * Supprime toutes les colonnes SAUF ceux qui sont dans la liste des noms à garder
     * 
     * @param noms
     */
    public void SupprColonnesSaufListe(ArrayList<String> noms) {

        List<String> parametres = new ArrayList<>(lines.get(0));
    
        //contient les noms de colonne à suppr
        List<String> ListeColonnesSuppr = new ArrayList<>();

        for (String parametre : parametres) {

            //si on a le parametre n'est pas dans la liste
            if (!noms.contains(parametre)) { 

                ListeColonnesSuppr.add(parametre);

            }
    }

        // On supprime chaque colonne qui est dans la liste des colonnes à suppr
        for (String colonne : ListeColonnesSuppr) {
            SupprColonne(colonne);
    }
    }


    

    
    

    

    public static void main(String[] args) {

        ReadCSV r = new ReadCSV("Data/campagne/mackerel.97442.csv", ";");

        try {r.Read();

        }  catch (ExceptionCSVDonneesManquantes e) {
            System.err.println(e.getMessage());
            e.printStackTrace();

        } catch (IOException e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
        }



        System.out.println("les 3ières lignes du tableau : ");
        r.Head(3);

        System.out.println();
        System.out.println("les 3ières lignes du tableau sans la colonne Station : ");
        r.SupprColonne("Station");
        r.Head(3);

        System.out.println();
        System.out.println("les 3ières lignes du tableau avec Depth en Profondeur : ");
        r.RenommerColonne("Depth", "Profondeur");
        r.Head(3);

        System.out.println();
        System.out.println("les 3ières lignes du tableau avec seulement Profondeur et Latitude : ");
        ArrayList<String> parametres = new ArrayList<>();
        parametres.add("Profondeur");
        parametres.add("Latitude");
        r.SupprColonnesSaufListe(parametres);
        r.Head(3);

        System.out.println();
        ReadCSV r2 = new ReadCSV("Data/combine/ParasitesPeru2021.csv", ",");

        try {r2.Read();

        }  catch (ExceptionCSVDonneesManquantes e) {
            System.err.println(e.getMessage());
            e.printStackTrace();

        } catch (IOException e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
        }

        System.out.println("les 3ières lignes du tableau : ");
        r2.Head(3);
    }

}
