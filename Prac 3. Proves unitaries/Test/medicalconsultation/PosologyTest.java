package medicalconsultation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PosologyTest {

    private Posology posology;

    @BeforeEach
    void setUp() {
        posology = new Posology(2.0f, 24.0f, FqUnit.HOUR);
    }

    @Test
    void createPosologyCorrectly() {
        assertNotNull(posology);
        assertEquals(2.0f, posology.getDose());
        assertEquals(24.0f, posology.getFreq());
        assertEquals(FqUnit.HOUR, posology.getFreqUnit());
    }

    @Test
    void changeDose() {
        posology.setDose(3.0f);

        assertEquals(3.0f, posology.getDose());
    }

    @Test
    void changeFrequency() {
        posology.setFreq(12.0f);

        assertEquals(12.0f, posology.getFreq());
    }

    @Test
    void changeFrequencyUnit() {
        posology.setFreqUnit(FqUnit.DAY);

        assertEquals(FqUnit.DAY, posology.getFreqUnit());
    }

    @Test
    void changeAllAttributes() {
        posology.setDose(5.0f);
        posology.setFreq(2.0f);
        posology.setFreqUnit(FqUnit.WEEK);

        assertEquals(5.0f, posology.getDose());
        assertEquals(2.0f, posology.getFreq());
        assertEquals(FqUnit.WEEK, posology.getFreqUnit());
    }

}
