package medicalconsultation;

import data.HealthCardID;
import data.ProductID;
import org.IncorrectParametersException;
import org.IncorrectTakingGuidelinesException;
import org.ProductAlreadyInPrescriptionException;
import org.ProductNotInPrescriptionException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

public class MedicalPrescriptionTest {
    private HealthCardID cip;
    private ProductID product1;
    private ProductID product2;
    private String[] guideline;
    private MedicalPrescription prescription;

    @BeforeEach
    void setup(){
        cip = new HealthCardID("1234567890abcdef");
        product1 = new ProductID("1234");
        product2 = new ProductID("5678");
        guideline = new String[]{"AFTERLUNCH", "7", "1", "8", "HOUR", "With water"};
        prescription = new MedicalPrescription(cip, 1234, "Resfriado");
    }

    @Test
    public void testValuesAreInitialized(){
        assertEquals(cip, prescription.getCip());
        assertEquals(1234, prescription.getMembShipNumb());
        assertEquals("Resfriado", prescription.getIllness());
        assertNull(prescription.getPrescCode());
        assertNull(prescription.getPrescDate());
        assertNull(prescription.getEndDate());
        assertNull(prescription.geteSign());
    }

    @Test
    public void testRejectsIncorrectParameters(){
        assertThrows(IncorrectParametersException.class, ()-> new MedicalPrescription(null, 1234, "Resfriado"));
        assertThrows(IncorrectParametersException.class, ()-> new MedicalPrescription(cip, 0, "Resfriado"));
        assertThrows(IncorrectParametersException.class, ()-> new MedicalPrescription(cip, 1234, null));
        assertThrows(IncorrectParametersException.class, ()-> new MedicalPrescription(cip, 1234, " "));
    }

    @Test
    public void testAddLine(){
        prescription.addLine(product1, guideline, 2);

        assertEquals(2, prescription.getPrescriptionLines().get(product1).getQuantity());
        assertNotNull(prescription.getPrescriptionLines().get(product1).getTakingGuideline());
    }

    @Test
    public void testRejectRepeatedProduct(){
        prescription.addLine(product1, guideline, 2);

        assertThrows(ProductAlreadyInPrescriptionException.class, ()-> prescription.addLine(product1, guideline, 5));
        assertEquals(2, prescription.getPrescriptionLines().get(product1).getQuantity());
    }

    @Test
    public void testRejectsMissingData(){
        assertThrows(IncorrectTakingGuidelinesException.class, ()-> prescription.addLine(null, guideline, 1));
        assertThrows(IncorrectTakingGuidelinesException.class, ()-> prescription.addLine(product1, null, 1));
        assertThrows(IncorrectTakingGuidelinesException.class, ()-> prescription.addLine(product1, guideline, 0));
        assertThrows(IncorrectTakingGuidelinesException.class, ()-> prescription.addLine(null, new String[]{"AFTERLUNCH"}, 1));
    }

    @Test
    public void testModifyDoseOnlyChangesOneLine(){
        prescription.addLine(product1, guideline, 1);
        prescription.addLine(product2, guideline, 1);

        prescription.modifyDoseInLine(product1, 3f);

        assertEquals(3f, prescription.getPrescriptionLines().get(product1).getTakingGuideline().getPosology().getDose());
        assertEquals(1f, prescription.getPrescriptionLines().get(product2).getTakingGuideline().getPosology().getDose());

    }

    @Test
    public void testRemoveOnlyRemovesOneLine(){
        prescription.addLine(product1, guideline, 1);
        prescription.addLine(product2, guideline, 4);

        prescription.removeLine(product1);

        assertFalse(prescription.getPrescriptionLines().containsKey(product1));
        assertEquals(4, prescription.getPrescriptionLines().get(product2).getQuantity());

    }

    @Test
    void testRemoveMissingProductThrows() {
        assertThrows(ProductNotInPrescriptionException.class, () -> prescription.removeLine(product1));
    }
}
