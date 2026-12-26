package exceptions;

public class AnyCurrentPrescriptionException extends Exception{

    public AnyCurrentPrescriptionException(String message){
        super(message);
    }
    // "The patient has no active prescription for his illness."
}
