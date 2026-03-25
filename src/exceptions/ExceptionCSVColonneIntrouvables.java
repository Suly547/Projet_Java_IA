package exceptions;

public class ExceptionCSVColonneIntrouvables extends Exception {
    
    public ExceptionCSVColonneIntrouvables() {
        super("La colonne recherché est introuvable");
    }

}
