package data;

import org.EmptyConstructorException;
import org.IncorrectIDFormatException;

final public class ProductId {

    private final String productID;

    public ProductId(String id){
        if(id == null){
            throw new EmptyConstructorException("No es pot passar un codi buit.");
        }
        for(int i=0; i<id.length(); i++) {
            if (!Character.isDigit(id.charAt(i))) {
                throw new IncorrectIDFormatException("La identificació només pot contenir nombres.");
            }
        }
        if(id.length() != 4){
            throw new IncorrectIDFormatException("La identificació no pot contenir més de 5 caràcters.");
        }
        this.productID = id;
    }

    public String getProductID(){return productID;}

    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if(o == null || o.getClass() != this.getClass()){
            return false;
        }
        ProductId pID = (ProductId) o;
        return this.productID.equals(pID.productID);
    }

    @Override
    public int hashCode(){
        return productID.hashCode();
    }

    @Override
    public String toString(){
        return "HealthCardID {"+"personal code='"+productID+'\''+'}';
    }
}
