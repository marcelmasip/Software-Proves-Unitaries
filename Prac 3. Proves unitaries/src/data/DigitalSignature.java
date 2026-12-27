package data;

import org.EmptyConstructorException;

import java.util.Arrays;

final public class DigitalSignature {

    private final byte[] signature;

    public DigitalSignature(byte[] sig) throws EmptyConstructorException{
        if (sig == null){throw new EmptyConstructorException("No es pot passar una firma buida");}
        this.signature = sig.clone();
    }

    public byte[] getSignature() {
        return signature.clone();
    }

    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if(o == null || o.getClass() != this.getClass()){
            return false;
        }
        DigitalSignature otherSign = (DigitalSignature) o;
        return Arrays.equals(signature, otherSign.signature);
    }

    @Override
    public int hashCode(){
        return Arrays.hashCode(signature);
    }

    @Override
    public String toString(){
        return "DigitalSignature {"+"signature='"+Arrays.toString(signature)+'\''+'}';
    }
}
