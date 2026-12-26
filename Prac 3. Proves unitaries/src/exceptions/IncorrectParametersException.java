package exceptions;

public class IncorrectParametersException extends Exception{

    public IncorrectParametersException(String message){
        super(message);
    }
    // "One or more of the parameters provided are invalid"
}
