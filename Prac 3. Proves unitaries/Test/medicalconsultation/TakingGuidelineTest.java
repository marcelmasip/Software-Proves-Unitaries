
package medicalconsultation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TakingGuidelineTest {

    private TakingGuideline guideline;

    @BeforeEach
    void setUp() {
        guideline = new TakingGuideline(
                dayMoment.AFTERBREAKFAST,
                7.0f,
                2.0f,
                24.0f,
                FqUnit.HOUR,
                "Take with water"
        );
    }

    @Test
    void createTakingGuidelineCorrectly() {
        assertNotNull(guideline);

        assertEquals(dayMoment.AFTERBREAKFAST, guideline.getdMoment());

        assertEquals(7.0f, guideline.getDuration());

        assertNotNull(guideline.getPosology());

        assertEquals(2.0f, guideline.getPosology().getDose());

        assertEquals(24.0f, guideline.getPosology().getFreq());

        assertEquals(FqUnit.HOUR, guideline.getPosology().getFreqUnit());

        assertEquals("Take with water", guideline.getInstructions());
    }

    @Test
    void changeDayMoment() {
        guideline.setdMoment(dayMoment.AFTERLUNCH);

        assertEquals(dayMoment.AFTERLUNCH, guideline.getdMoment());
    }

    @Test
    void changeDuration() {
        guideline.setDuration(10.0f);

        assertEquals(10.0f, guideline.getDuration());
    }

    @Test
    void changeInstructions() {
        guideline.setInstructions("Take before sleeping");
        assertEquals("Take before sleeping", guideline.getInstructions());
    }

    @Test
    void changePosologyDose() {
        guideline.getPosology().setDose(5.0f);
        assertEquals(5.0f, guideline.getPosology().getDose());
    }

    @Test
    void changePosologyFrequency() {
        guideline.getPosology().setFreq(2.0f);
        assertEquals(2.0f, guideline.getPosology().getFreq());
    }

    @Test
    void changePosologyFrequencyUnit() {
        guideline.getPosology().setFreqUnit(FqUnit.DAY);
        assertEquals(FqUnit.DAY, guideline.getPosology().getFreqUnit());
    }

    @Test
    void changePosology() {
        Posology newPosology = new Posology(5.0f, 12.0f, FqUnit.DAY);
        guideline.setPosology(newPosology);
        assertSame(newPosology, guideline.getPosology());
    }
}
