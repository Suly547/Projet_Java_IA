package exceptions;

public class ExceptionDonneesManquantes extends Exception {
    
    public ExceptionDonneesManquantes() {
        super("Il manque des données dans le fichier .csv");
    }

}
