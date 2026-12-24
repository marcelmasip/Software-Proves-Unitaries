package data;

import org.EmptyConstructorException;
import org.IncorrectIDFormatException;

final public class ePrescripCode {

    private final String PrescCode;

    public ePrescripCode(String code){
        if(code == null){
            throw new EmptyConstructorException("No es pot passar un codi buit.");
        }
        for(int i=0; i<code.length(); i++) {
            if (!Character.isLetterOrDigit(code.charAt(i))) {
                throw new IncorrectIDFormatException("La prescripicó no pot contenir caràcters especials.");
            }
        }
        if(code.length() != 12){
            throw new IncorrectIDFormatException("La identificació no pot contenir més de 5 caràcters.");
        }
        this.PrescCode = code;
    }

    public String getPrescCode(){return PrescCode;}

    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if(o == null || o.getClass() != this.getClass()){
            return false;
        }
        ePrescripCode ePC = (ePrescripCode) o;
        return this.PrescCode.equals(ePC.PrescCode);
    }

    @Override
    public int hashCode(){
        return PrescCode.hashCode();
    }

    @Override
    public String toString(){
        return "HealthCardID {"+"personal code='"+PrescCode+'\''+'}';
    }
}
