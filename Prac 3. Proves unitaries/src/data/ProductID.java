package data;

import org.EmptyConstructorException;
import org.IncorrectIDFormatException;

final public class ProductID {

    private final String productID;

    public ProductID(String ID) throws  EmptyConstructorException, IncorrectIDFormatException{
        if(ID == null){
            throw new EmptyConstructorException("No es pot passar un codi buit.");
        }
        for(int i=0; i<ID.length(); i++) {
            if (!Character.isDigit(ID.charAt(i))) {
                throw new IncorrectIDFormatException("La identificació només pot contenir nombres.");
            }
        }
        if(ID.length() != 4){
            throw new IncorrectIDFormatException("La identificació ha de tenir exactament 4 caràcters.");
        }
        this.productID = ID;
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
        ProductID pID = (ProductID) o;
        return this.productID.equals(pID.productID);
    }

    @Override
    public int hashCode(){
        return productID.hashCode();
    }

    @Override
    public String toString(){
        return "ProductId {"+"id='"+productID+'\''+'}';
    }
}
