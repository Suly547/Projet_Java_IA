package exceptions;

public class ExceptionCSVDonneesManquantes extends Exception {
    
    public ExceptionCSVDonneesManquantes() {
        super("Il manque des données dans le fichier .csv");
    }

}
