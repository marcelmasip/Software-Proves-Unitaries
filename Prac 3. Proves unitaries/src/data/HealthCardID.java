package data;

import org.EmptyConstructorException;
import org.IncorrectIDFormatException;

final public class HealthCardID {
    private final String personalID;

    public HealthCardID(String code) throws EmptyConstructorException, IncorrectIDFormatException{
        if(code == null){
            throw new EmptyConstructorException("No es pot passar un codi buit.");
        }
        for(int i=0; i<code.length(); i++) {
            if (!Character.isLetterOrDigit(code.charAt(i))) {
                throw new IncorrectIDFormatException("La identificació no pot contenir caràcters especials.");
            }
        }
        if(code.length() != 16){
            throw new IncorrectIDFormatException("La identificació ha de tenir exactament 16 caràcters.");
        }

        this.personalID = code;
    }

    public String getPersonalID(){
        return personalID;
    }

    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if(o == null || o.getClass() != this.getClass()){
            return false;
        }
        HealthCardID hcardID = (HealthCardID) o;
        return personalID.equals(hcardID.personalID);
    }

    @Override
    public int hashCode(){
        return personalID.hashCode();
    }

    @Override
    public String toString(){
        return "HealthCardID {"+"personal code='"+personalID+'\''+'}';
    }
}
