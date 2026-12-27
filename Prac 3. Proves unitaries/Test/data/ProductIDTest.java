package data;

import org.EmptyConstructorException;
import org.IncorrectIDFormatException;

import java.util.List;

public class ProductIDTest implements DataTests{

    @Override
    public Object create(String cip) throws EmptyConstructorException, IncorrectIDFormatException {
        return new ProductID(cip);
    }

    @Override
    public List<String> Wrongcodes(){
        return List.of("1", "a", "*", "1d6fdjh", "e1tg7uhegrjvi-wu", "abcd", "zzzz", "12345", "123");
    }

    public List<String> Validcodes(){
        return List.of("1234", "2376", "8739");
    }
}
