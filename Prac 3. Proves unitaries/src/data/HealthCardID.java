package data;

import org.*;

final public class HealthCardId {
    private final String personalID;

    public HealthCardId(String code){
        if(code == null){
            throw new EmptyConstructorException("No es pot passar un codi buit.");
        }
        for(int i=0; i<code.length(); i++) {
            if (!Character.isLetterOrDigit(code.charAt(i))) {
                throw new IncorrectIDFormatException("La identificació no pot contenir caràcters especials.");
            }
        }
        if(code.length() != 10){
            throw new IncorrectIDFormatException("La identificació no pot contenir més de 5 caràcters.");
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
        HealthCardId hcardID = (HealthCardId) o;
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
