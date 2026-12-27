package medicalconsultation;

import data.HealthCardID;
import org.*;
import java.net.ConnectException;
import services.dobles.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ConsultationTerminalTest {

    private ConsultationTerminal terminal;
    private HealthCardID cip;
    private String illness;

    @BeforeEach
    void setUp() throws Exception {
        terminal = new ConsultationTerminal();
        cip = new HealthCardID("1234567890ABCDEF");
        illness = "Diabetes";
    }

    @Test
    void initRevisionConnectionFails() {

        terminal.setHealthNationalService(new SNSConnectionFails());

        assertThrows(ConnectException.class, () -> {
            terminal.initRevision(cip, illness);
        });
    }

    @Test
    void initRevisionPatientNotFound() {

        terminal.setHealthNationalService(new SNSPatientNotFound());

        assertThrows(HealthCardIDException.class, () -> {
            terminal.initRevision(cip, illness);
        });
    }

    @Test
    void initRevisionNoPrescription() {

        terminal.setHealthNationalService(new SNSNoPrescription());

        assertThrows(AnyCurrentPrescriptionException.class, () -> {
            terminal.initRevision(cip, illness);
        });
    }

    @Test
    void initRevisionSuccessfully() {

        terminal.setHealthNationalService(new SNSWorking());

        assertDoesNotThrow(() -> {
            terminal.initRevision(cip, illness);
        });
    }

    @Test
    void failedRevisionDoesNotEnableHistoryEdition() {

        terminal.setHealthNationalService(new SNSNoPrescription());

        assertThrows(AnyCurrentPrescriptionException.class, () -> {
            terminal.initRevision(cip, illness);
        });

        assertThrows(ProceduralException.class, () -> {
            terminal.getLastDiagnTest();
        });
    }


    @Test
    void getLastDiagnTestWithoutRevision() {

        assertThrows(ProceduralException.class, () -> {
            terminal.getLastDiagnTest();
        });
    }

    @Test
    void getLastDiagnTestCorruptedReport() throws Exception {

        terminal.setHealthNationalService(new SNSWorking());

        terminal.initRevision(cip, illness);

        assertThrows(MedicalReportCorruptedException.class, () -> {
            terminal.getLastDiagnTest();
        });
    }

    @Test
    void getLastDiagnTestSuccessfully() throws Exception {

        MedicalHistory history = new MedicalHistory(cip, 1234);
        MedicalReport report = new MedicalReport(cip, 1234, illness);

        history.setLastMedicalReport(report);

        terminal.setHealthNationalService(new SNSWorking() {

            @Override
            public MedicalHistory getMedicalHistory(HealthCardID cip) {
                return history;
            }
        });

        terminal.initRevision(cip, illness);

        assertDoesNotThrow(() -> {
            terminal.getLastDiagnTest();
        });
    }

}