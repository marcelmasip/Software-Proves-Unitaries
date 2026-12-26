package exceptions;

public class HealthCardIDException extends Exception{

    public HealthCardIDException(String message){
        super(message);
    }
    // "The patient identifier is not registered in the HealthNationalService"
}
