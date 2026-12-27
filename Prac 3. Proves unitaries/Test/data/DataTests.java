package data;

import org.EmptyConstructorException;
import org.IncorrectIDFormatException;
import org.junit.Test;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;


public interface DataTests {

    Object create(String code) throws EmptyConstructorException, IncorrectIDFormatException;
    List<String> Wrongcodes();
    List<String> Validcodes();


    @Test
    default void testNullCodeThrows(){
        assertThrows(EmptyConstructorException.class, ()-> create(null));
    }

    @Test
    default void testWrongCodeFormat(){
        for(String cip: Wrongcodes()) {
            assertThrows(IncorrectIDFormatException.class, () -> create(cip));
        }
    }

    @Test
    default void testValidCodeDoesntThrow(){
        for(String cip: Validcodes()) {
            assertDoesNotThrow(() -> create(cip));
        }
    }
}
