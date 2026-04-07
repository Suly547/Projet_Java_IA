package tool;
 
import java.io.*;
import java.nio.file.SecureDirectoryStream;
import java.util.*;
import poisson.*;
import contenu.PartieDeCorps;
import exceptions.ExceptionCSVDonneesManquantes;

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

            //on crée un Map avec un parametre (String)
            Map<String, List<String>> populations = new LinkedHashMap<>();


            
        }

        

        

    }

}
    