package exceptions;

public class ProceduralException extends RuntimeException{
    public ProceduralException(String message) {
        super(message);
    }
    // "The required previous steps have not been completed successfully."
}
