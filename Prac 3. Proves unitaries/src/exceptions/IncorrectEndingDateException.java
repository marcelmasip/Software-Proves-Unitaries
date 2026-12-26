package exceptions;

public class IncorrectEndingDateException extends Exception{

    public IncorrectEndingDateException(String message){
        super(message);
    }
    // "The given date is invalid (in the past, today or too close to the current date)."

}
