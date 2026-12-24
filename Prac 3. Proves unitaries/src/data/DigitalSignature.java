package data;

import org.EmptyConstructorException;

final public class DigitalSignature {

    private byte[] signature;

    public DigitalSignature(byte[] sig){
        if (sig == null){throw new EmptyConstructorException("No es pot passar una firma buida");}
        this.signature = sig;
    }


}
