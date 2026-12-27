package medicalconsultation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrescriptionLineTest {
    TakingGuideline guideline;
    private MedicalPrescription.PrescriptionLine line;


    @BeforeEach
    void setup(){
        guideline = new TakingGuideline(dayMoment.AFTERLUNCH, 7f, 1.5f, 8f, FqUnit.HOUR, "With water");
        line = new MedicalPrescription.PrescriptionLine(guideline, 2);
    }

    @Test
    public void testGuidelineVerification(){
        assertEquals(guideline, line.getTakingGuideline());
    }

    @Test
    public void testQuantityVerification(){
        assertEquals(2, line.getQuantity());
    }
}
