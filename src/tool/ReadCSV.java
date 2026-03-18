package tool;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * Classe ReadCSV va nous permettre de créer et d'implementer des Poisson dans
 * une Espece à partir de fichier CSV
 *
 * @author Maxence
 * @version 18/03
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

    /*
Read permet d'afficher dans la console le .csv
     */
    public void PrintConsole() {
        String line;

        try {
            reader = new BufferedReader(new FileReader(file));
            line = reader.readLine();
            while (line != null) {

                String[] row = line.split(separateur);

                lines.add(Arrays.asList(row));

                for (String index : row) {
                    System.out.printf("%-10s", index);
                }

                line = reader.readLine();

            }

            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * Convertis le .csv en double tableau
     */
    public void Read() {
        String line;

        try {
            reader = new BufferedReader(new FileReader(file));
            line = reader.readLine();
            while (line != null) {

                String[] row = line.split(separateur);

                lines.add(Arrays.asList(row)); //on stock la ligne dans le double tableau

                line = reader.readLine();

            }

            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * affiche dans la console les 1ers éléments de la liste de liste
     *
     * @param n c'est le nombre de 1ères lignes affichés
     */
    public void PrintFirst(int n) {

        for (int i = 0; i < n; i++) {

            System.out.println(lines.get(i));
        }

    }

    /**
     * supprime la colonne avec le parametre/mot s
     *
     * @param s c'est la colonne a supprimé
     */
    public void SupprColonne(String s) {

        List<List<String>> newLines = new ArrayList<>();

        int indexS = lines.get(0).indexOf(s);

        for (List<String> line : lines) { //pour chaque lignes 

        }

    }

    public static void main(String[] args) {
        ReadCSV r = new ReadCSV("main/Data/campagne/mackerel.97442.csv", ";");
        r.PrintConsole();
        r.Read();
        System.out.println("les 5ères lignes du tableau : ");
        r.PrintFirst(1);
        r.SupprColonne("Station");
        r.PrintFirst(1);
    }

}
