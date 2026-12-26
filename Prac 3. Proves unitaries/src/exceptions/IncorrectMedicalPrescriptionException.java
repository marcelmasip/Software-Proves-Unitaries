package exceptions;

public class IncorrectMedicalPrescriptionException extends Exception{

    public IncorrectMedicalPrescriptionException(String message){
        super(message);
    }
    // "The medical prescription contains invalid information or is incomplete"
}
