
package medicalconsultation;

import data.HealthCardID;
import org.IncorrectParametersException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MedicalHistoryTest {

    private MedicalHistory history;
    private HealthCardID cip;

    @BeforeEach
    void setUp() throws IncorrectParametersException {
        cip = new HealthCardID("1234567890123456");
        history = new MedicalHistory(cip, 123);
    }

    @Test
    void createMedicalHistoryCorrectly() {
        assertNotNull(history);

        assertEquals(cip, history.getCip());

        assertEquals(123, history.getMembShipNumb());

        assertNotNull(history.getHistory());
    }

    @Test
    void createMedicalHistoryWithNullCip() {
        assertThrows(IncorrectParametersException.class,
                () -> new MedicalHistory(null, 123));
    }

    @Test
    void createMedicalHistoryWithInvalidMembershipNumber() {
        assertThrows(IncorrectParametersException.class,
                () -> new MedicalHistory(cip, -1));
    }

    @Test
    void addMedicalHistoryAnnotation() {
        history.addMedicalHistoryAnnotations(
                "Patient reports headache"
        );

        assertTrue(history.getHistory().contains(
                "Patient reports headache"
        ));
    }

    @Test
    void addMultipleMedicalHistoryAnnotations() {
        history.addMedicalHistoryAnnotations(
                "Patient reports headache"
        );

        history.addMedicalHistoryAnnotations(
                "Blood pressure checked"
        );

        assertTrue(history.getHistory().contains(
                "Patient reports headache"
        ));

        assertTrue(history.getHistory().contains(
                "Blood pressure checked"
        ));
    }

    @Test
    void changeDoctor() {
        history.setNewDoctor(456);

        assertEquals(456, history.getMembShipNumb());
    }


    @Test
    void getLastMedicalReport() throws IncorrectParametersException {
        MedicalReport report = new MedicalReport(cip, 123, "Diabetes");

        history.setLastMedicalReport(report);

        assertSame(report, history.getLastMedicalReport());
    }

    @Test
    void replaceLastMedicalReport() throws IncorrectParametersException {
        MedicalReport firstReport =
                new MedicalReport(cip, 123, "Diabetes");

        MedicalReport secondReport =
                new MedicalReport(cip, 123, "Diabetes");

        history.setLastMedicalReport(firstReport);
        history.setLastMedicalReport(secondReport);

        assertSame(secondReport, history.getLastMedicalReport());
    }

    @Test
    void setLastMedicalReportToNull() {
        history.setLastMedicalReport(null);

        assertNull(history.getLastMedicalReport());
    }

}
