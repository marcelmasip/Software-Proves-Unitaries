package data;

import org.EmptyConstructorException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class DigitalSignatureTest{

   @Test
    void testNullSignatureThrows(){
       assertThrows(EmptyConstructorException.class, ()-> new DigitalSignature(null));
   }

   @Test
    void testValidSignatureDoesntThrow(){
       assertDoesNotThrow(()-> new DigitalSignature(new byte[]{1,2,3,4,5}));
   }
}
