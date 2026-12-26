package exceptions;

public class BadMedicalAppointmentException extends Exception{

    public BadMedicalAppointmentException(String message){
        super(message);
    }
    // "Some data is invalid or the date is incompatible."
}
