package tool;
 
import java.io.*;
import java.nio.file.SecureDirectoryStream;
import java.util.*;
import poisson.*;
import contenu.PartieDeCorps;
import exceptions.ExceptionCSVDonneesManquantes;

public class ReadCSVindividu extends ReadCSV {
    
    private List<Poisson> poissons;

    private List<String> partieDuCorpsDansCSV;

    private String nomEspece;

    public ReadCSVindividu(String file, String separateur, List<String>  partieDuCorpsDansCSV, String nomEspece) {
        super(file, separateur);
        this.partieDuCorpsDansCSV = partieDuCorpsDansCSV;
        this.nomEspece = nomEspece;
    }

    /**
     * créer un poisson pour une ligne (avec son indice)
     * 
     * @param i indice de la ligne à transformer en objet Poisson
     */
    public Poisson createPoisson(int i) {

    double longueur;
    try {
        int iLongueur = lines.get(0).indexOf("Longueur");
        String vLongueur = lines.get(i).get(iLongueur);
        longueur = Double.parseDouble(vLongueur);
    } catch(Exception e) {
        longueur = -1;
    }

    double poids;
    try {
        int iPoids = lines.get(0).indexOf("Poids");
        String vPoids = lines.get(i).get(iPoids);
        poids = Double.parseDouble(vPoids);
    } catch(Exception e) {
        poids = -1;
    }

    double taille;
    try {
        int iTaille = lines.get(0).indexOf("Taille");
        String vTaille = lines.get(i).get(iTaille);
        taille = Double.parseDouble(vTaille);
    } catch(Exception e) {
        taille = -1;
    }

    Double infestation;
    try {
        int iInfestation = lines.get(0).indexOf("Infestation");
        String vInfestation = lines.get(i).get(iInfestation);
        infestation = Double.parseDouble(vInfestation);
    } catch(Exception e) {
        infestation = -1.0;
    }

    PartieDeCorps[] tabCorps = new PartieDeCorps[partieDuCorpsDansCSV.size()];

    for(int y = 0; y < partieDuCorpsDansCSV.size(); y++) {
        try {

            int iPartie = lines.get(0).indexOf(partieDuCorpsDansCSV.get(y));
            String vPartie = lines.get(i).get(iPartie);
            String name = partieDuCorpsDansCSV.get(y);
            int valeur = Integer.parseInt(vPartie);
            PartieDeCorps partie = new PartieDeCorps(name, valeur);
            tabCorps[y] = partie;

        } catch(Exception e) {
            tabCorps[y] = new PartieDeCorps(partieDuCorpsDansCSV.get(y), 0);
        }
    }

    Poisson p = new Poisson(this.nomEspece, longueur, poids, taille, infestation, tabCorps);
    return p;
}

    /**
     * créer une espece à partir de la la fonction createPoisson()
     * @return
     */
    public Espece createEspece() {

        int nbLignes = lines.size() - 1; 
        ArrayList<Poisson> poissons = new ArrayList<>(); 
        
        for (int i = 1; i < nbLignes; i++) {
            Poisson p = createPoisson(i);
            System.out.println(p);
            poissons.add(p);
        }
        

        Espece e = new Espece("nomEspece");
        e.setPopulation(poissons);
        return e;
    }

    public static void main(String[] args) {

        List<String> cP = new ArrayList<>();
        cP.add("Anisakis_abdominalcavity");     

        ReadCSVindividu in = new ReadCSVindividu("Data/campagne/mackerel.97442.csv", ";", cP, "mackrel");


        try {in.Read();

        }  catch (ExceptionCSVDonneesManquantes e) {
            System.err.println(e.getMessage());
            e.printStackTrace();

        } catch (IOException e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
        }

        in.RenommerColonne("StandardLength", "Longueur");
        in.Head(3);

        Espece espece = in.createEspece();

        System.out.println(espece);

        

    }
}
