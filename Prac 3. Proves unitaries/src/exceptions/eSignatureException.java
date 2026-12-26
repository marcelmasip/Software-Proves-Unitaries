package exceptions;

public class eSignatureException extends Exception{

    public eSignatureException(String message){
        super(message);
    }
    // "Something went wrong while applying the electronic signature."
}
