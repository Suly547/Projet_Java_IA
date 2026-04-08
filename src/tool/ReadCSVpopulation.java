package tool;
 
import java.io.*;
import java.nio.file.SecureDirectoryStream;
import java.util.*;
import poisson.*;
import contenu.PartieDeCorps;
import exceptions.ExceptionCSVDonneesManquantes;
import tool.NettoyageCSV;

/**
 *
 * Classe ReadCSVIndividu va nous permettre de créer et d'implementer des populations 
 *
 * @author Maxence
 * @version 07/04
 *  
 */

public class ReadCSVpopulation extends ReadCSV {
    
    /**
     * 1ère ligne du tableau
     */
    private List<String> ligne1;

    /**
     * Map qui contient toutes les infos d'une ligne
     * Son espece, sa donnée et ses résultats
     * ex: "Trachurus-> "Prévalence" -> ["64.76", "62.5", "70", "62.86"]
     */
    private Map<String, Map<String, List<String>>> populations;

    public ReadCSVpopulation(String file, String separateur) {
        super(file, separateur);
        this.populations = new LinkedHashMap<>();
    }

    public void nettoyer() {

        NettoyageCSV n = new NettoyageCSV(lines);

        for (String espece : populations.keySet()) {
            for (String parametre : populations.get(espece).keySet()) {
 
                List<String> valeurs = populations.get(espece).get(parametre);
 
                n.retirerAberrantesIQR(valeurs);
 
                n.completerParMoyenne(valeurs);
            }
        }
    }

    /**
     * crée la population avec chaque ligne qui donne le nom de l'espece et le parametre
     */
    public void create() throws ExceptionCSVDonneesManquantes, IOException {

        this.Read();

        this.ligne1 = lines.get(0);

        //pour chaque ligne
        for (int i = 1; i < lines.size(); i++) {

            List<String> row = lines.get(i);

            String espece = row.get(0);    
            String parametre = row.get(1);   

            //faire un tableau avec les valeurs
            List<String> resultats = new ArrayList<>();
            for (int j = 2; j < row.size(); j++) {
                resultats.add(row.get(j));
            }

            //si c'est une nouvelle espece, on crée un nouveau map
            populations.putIfAbsent(espece, new LinkedHashMap<>());

            //on crée un Map avec un parametre (String) et on le rajoute à son espece
            populations.get(espece).put(parametre, resultats);


            
        }
    }

    //renome le nom d'un parametre
    public void RenommerParametre(String oldNom, String newNom) {
 
        for (String espece : populations.keySet()) {
            Map<String, List<String>> params = populations.get(espece);
 
            if (params.containsKey(oldNom)) {
  
                List<String> valeurs = params.remove(oldNom);
                params.put(newNom, valeurs);

            }
        }
    }

        //fonction qui créer les especes
            public List<Espece> createEspeces() {
 
        NettoyageCSV n = new NettoyageCSV(lines);
        List<Espece> resultat = new ArrayList<>();
 
 
        int nbColonnes = ligne1.size() - 2; 
 
        for (String nomEspece : populations.keySet()) {
            Map<String, List<String>> params = populations.get(nomEspece);
 
            for (int col = 0; col < nbColonnes; col++) {
 
                String annee = ligne1.get(col + 2); 
      
 
                Espece e = new Espece(nomEspece + "_" + annee);
 
                e.setQuantite  (parseIntCol   (n,params,"N", col));
                e.setLongueur  (parseDoubleCol(n, params,"Longueur moyenne (cm)", col));
                e.setPoids     (parseDoubleCol(n, params,"Poids moyen (g)", col));
                e.setPrevalence(parseDoubleCol(n, params, "Prévalence (%)", col));
                e.setAbondance (parseDoubleCol(n, params, "Abondance moyenne", col));
                e.setIntensite (parseDoubleCol(n, params, "Intensité moyenne", col));
 
                resultat.add(e);
                System.out.println(e);
            }
        }
 
        return resultat;
    }

 
    private double parseDoubleCol(NettoyageCSV n, Map<String, List<String>> params,
                                  String parametre, int col) {
        List<String> vals = params.get(parametre);
        if (vals == null || col >= vals.size()) return -1;
        String v = vals.get(col);
        if (n.estManquante(v)) return -1;
        try { return Double.parseDouble(v.trim()); }
        catch (NumberFormatException e) { return -1; }
    }
 
    private int parseIntCol(NettoyageCSV n, Map<String, List<String>> params,String parametre, int col) {
        return (int) Math.round(parseDoubleCol(n, params, parametre, col));
    }
 


        

    public static void main(String[] args) {
 
        ReadCSVpopulation pop = new ReadCSVpopulation(
                "Data/test/peruReduitAvecErreur.csv", ",");
 
        try {
            pop.create();
        } catch (ExceptionCSVDonneesManquantes e) {
            System.err.println(e.getMessage()); return;
        } catch (IOException e) {
            System.err.println(e.getMessage()); return;
        }
 
        pop.nettoyer();
 
        List<Espece> especes = pop.createEspeces();
    }

}


    