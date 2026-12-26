package exceptions;

public class ProductNotInPrescriptionException extends Exception{

    public ProductNotInPrescriptionException(String message){
        super(message);
    }
    // "The product is not included in the medical prescription."
}
