package data;

import org.EmptyConstructorException;
import org.IncorrectIDFormatException;

import java.util.List;

public class ePrescripCodeTest implements DataTests{

    @Override
    public Object create(String cip) throws EmptyConstructorException, IncorrectIDFormatException {
        return new ePrescripCode(cip);
    }

    @Override
    public List<String> Wrongcodes(){
        return List.of("1", "a", "*", "1d6fdjh", "e1tg7uhegrjvi-wu");
    }

    public List<String> Validcodes(){
        return List.of("123456789012", "abcdefghijkl", "87fbwr82b239");
    }
}
