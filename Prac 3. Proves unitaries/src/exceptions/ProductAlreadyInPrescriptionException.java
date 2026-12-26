package exceptions;

public class ProductAlreadyInPrescriptionException extends Exception {

    public ProductAlreadyInPrescriptionException(String message){
        super(message);
    }
    // "The product is already included in the medical prescription."
}
