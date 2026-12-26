package data;

import org.EmptyConstructorException;
import org.IncorrectIDFormatException;

final public class ePrescripCode {

    private final String prescCode;

    public ePrescripCode(String code) throws EmptyConstructorException, IncorrectIDFormatException{
        if(code == null){
            throw new EmptyConstructorException("No es pot passar un codi buit.");
        }
        for(int i=0; i<code.length(); i++) {
            if (!Character.isLetterOrDigit(code.charAt(i))) {
                throw new IncorrectIDFormatException("La prescripicó no pot contenir caràcters especials.");
            }
        }
        if(code.length() != 12){
            throw new IncorrectIDFormatException("El codi ha de tenir exactament 12 caràcters.");
        }
        this.prescCode = code;
    }

    public String getPrescCode(){return prescCode;}

    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if(o == null || o.getClass() != this.getClass()){
            return false;
        }
        ePrescripCode ePC = (ePrescripCode) o;
        return this.prescCode.equals(ePC.prescCode);
    }

    @Override
    public int hashCode(){
        return prescCode.hashCode();
    }

    @Override
    public String toString(){
        return "ePrescripCode {"+"prescription code='"+ prescCode +'\''+'}';
    }
}
