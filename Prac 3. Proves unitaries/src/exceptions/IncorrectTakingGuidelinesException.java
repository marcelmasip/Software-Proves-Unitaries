package exceptions;

public class IncorrectTakingGuidelinesException extends Exception{

    public IncorrectTakingGuidelinesException(String message){
        super(message);
    }
    // "The taking guidelines or posology are invalid or incomplete."
}
