package medicalconsultation;

import data.DigitalSignature;
import data.HealthCardID;
import data.ProductID;
import org.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import services.HealthNationalService;
import services.dobles.*;
import java.net.ConnectException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class ConsultationTerminalTest {

    private static final String ILLNESS = "Diabetes";
    private static final String DIAGNOSIS = "Blood test results are normal.";
    private static final String ASSESSMENT = "Patient is stable.";
    private static final int DOCTOR_ID = 1234;

    private ConsultationTerminal terminal;
    private HealthCardID cip;
    private MedicalHistory history;
    private MedicalPrescription prescription;
    private DigitalSignature signature;
    private ProductID product;
    private String[] instructions;

    @BeforeEach
    void setUp() throws Exception {
        terminal = new ConsultationTerminal();
        cip = new HealthCardID("1234567890ABCDEF");
        history = new MedicalHistory(cip, DOCTOR_ID);
        history.setLastMedicalReport(new MedicalReport(cip, DOCTOR_ID, ILLNESS));
        prescription = new MedicalPrescription(cip, DOCTOR_ID, ILLNESS);
        signature = new DigitalSignature(new byte[]{1, 2, 3, 4});
        product = new ProductID("1234");
        instructions = new String[]{"AFTERBREAKFAST", "7", "1", "8", "HOUR", "With water"};
        terminal.setHealthNationalService(new SNSWorking() {
            @Override
            public MedicalHistory getMedicalHistory(HealthCardID patient) {
                return history;
            }

            @Override
            public MedicalPrescription getMedicalPrescription(HealthCardID patient, String illness) {
                return prescription;
            }
        });
        terminal.setMedicalAppointmentScheduling(new MASWorks());
    }

    // Cada paso prepara el estado que necesita el siguiente.
    private void startRevision() throws Exception {
        terminal.initRevision(cip, ILLNESS);
    }

    private void completeHistory() throws Exception {
        startRevision();
        terminal.getLastDiagnTest();
        terminal.enterDiagnTestAssess(DIAGNOSIS);
        terminal.enterMedicalAssessInHistory(ASSESSMENT);
    }

    private void startEdition() throws Exception {
        completeHistory();
        terminal.initMedicalPrescriptionEdition();
    }

    private void addMedicine() throws Exception {
        terminal.enterMedicineWithGuidelines(product, instructions, 1);
    }

    private void requestRemoval() throws Exception {
        startEdition();
        addMedicine();
        terminal.removeLine(product);
    }

    private Date daysFromToday(int days) {
        return Date.from(LocalDate.now().plusDays(days).atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    private void finishEdition() throws Exception {
        startEdition();
        terminal.enterTreatmentEndingDate(daysFromToday(7));
        terminal.finishMedicalPrescriptionEdition();
    }

    private void signPrescription() throws Exception {
        finishEdition();
        terminal.setDoctorSignature(signature);
        terminal.stampeeSignature();
    }

    private void validatePrescription() throws Exception {
        signPrescription();
        terminal.sendHistoryAndPrescription();
    }

    private void openScheduling() throws Exception {
        validatePrescription();
        terminal.accessMedicalScheduling();
    }

    private void bookRevision() throws Exception {
        terminal.setNextRevision(daysFromToday(15), LocalTime.of(10, 30), DOCTOR_ID, cip, ILLNESS);
    }

    // Inicio de la revisión e historia clínica

    @Test
    void initRevisionConnectionFails() {
        terminal.setHealthNationalService(new SNSConnectionFails());
        assertThrows(ConnectException.class, this::startRevision);
    }

    @Test
    void initRevisionPatientNotFound() {
        terminal.setHealthNationalService(new SNSPatientNotFound());
        assertThrows(HealthCardIDException.class, this::startRevision);
    }

    @Test
    void initRevisionNoPrescriptionKeepsHistoryClosed() {
        terminal.setHealthNationalService(new SNSNoPrescription());
        assertThrows(AnyCurrentPrescriptionException.class, this::startRevision);
        assertThrows(ProceduralException.class, terminal::getLastDiagnTest);
    }

    @Test
    void initRevisionSuccessfully() {
        assertDoesNotThrow(this::startRevision);
    }

    @Test
    void getLastDiagnTestWithoutRevision() {
        assertThrows(ProceduralException.class, terminal::getLastDiagnTest);
    }

    @Test
    void getLastDiagnTestCorruptedReport() throws Exception {
        terminal.setHealthNationalService(new SNSWorking()); // Historial sin informe
        startRevision();
        assertThrows(MedicalReportCorruptedException.class, terminal::getLastDiagnTest);
    }

    @Test
    void getLastDiagnTestSuccessfully() throws Exception {
        startRevision();
        assertDoesNotThrow(terminal::getLastDiagnTest);
    }

    @Test
    void enterDiagnTestAssessWithoutRevision() {
        assertThrows(ProceduralException.class, () -> terminal.enterDiagnTestAssess(DIAGNOSIS));
    }

    @Test
    void enterDiagnTestAssessWithoutConsultingReport() throws Exception {
        startRevision();
        assertThrows(ProceduralException.class, () -> terminal.enterDiagnTestAssess(DIAGNOSIS));
    }

    @Test
    void enterDiagnTestAssessSuccessfully() throws Exception {
        startRevision();
        terminal.getLastDiagnTest();
        terminal.enterDiagnTestAssess(DIAGNOSIS);
        assertTrue(history.getHistory().contains(DIAGNOSIS));
    }

    @Test
    void enterMedicalAssessInHistoryWithoutRevision() {
        assertThrows(ProceduralException.class, () -> terminal.enterMedicalAssessInHistory(ASSESSMENT));
    }

    @Test
    void enterMedicalAssessInHistorySuccessfully() throws Exception {
        completeHistory();
        assertTrue(history.getHistory().contains(DIAGNOSIS));
        assertTrue(history.getHistory().contains(ASSESSMENT));
    }

    // Edición de la receta y medicamentos

    @Test
    void initMedicalPrescriptionEditionWithoutRevision() {
        terminal.initMedicalPrescriptionEdition();
        assertThrows(ProceduralException.class, this::addMedicine);
    }

    @Test
    void initMedicalPrescriptionEditionSuccessfully() throws Exception {
        completeHistory();
        assertThrows(ProceduralException.class, this::addMedicine);
        terminal.initMedicalPrescriptionEdition();
        assertDoesNotThrow(this::addMedicine);
    }

    @Test
    void enterMedicineWithoutPrescriptionEdition() {
        assertThrows(ProceduralException.class, this::addMedicine);
    }

    @Test
    void enterMedicineWithGuidelinesSuccessfully() throws Exception {
        startEdition();
        addMedicine();
        assertTrue(prescription.getPrescriptionLines().containsKey(product));
        assertEquals(1, prescription.getPrescriptionLines().size());
    }

    @Test
    void enterMedicineAlreadyInPrescription() throws Exception {
        startEdition();
        addMedicine();
        assertThrows(ProductAlreadyInPrescriptionException.class, this::addMedicine);
        assertEquals(1, prescription.getPrescriptionLines().size());
    }

    @Test
    void enterMedicineWithIncorrectTakingGuidelines() throws Exception {
        startEdition();
        instructions[0] = "INVALID";
        assertThrows(IncorrectTakingGuidelinesException.class, this::addMedicine);
    }

    @Test
    void modifyDoseWithoutPrescriptionEdition() {
        assertThrows(ProceduralException.class, () -> terminal.modifyDoseInLine(product, 2.0f));
    }

    @Test
    void modifyDoseProductNotInPrescription() throws Exception {
        startEdition();
        assertThrows(ProductNotInPrescriptionException.class, () -> terminal.modifyDoseInLine(product, 2.0f));
    }

    @Test
    void modifyDoseInLineSuccessfully() throws Exception {
        var recorded = new MedicalPrescription(cip, DOCTOR_ID, ILLNESS) {
            ProductID modifiedProduct;
            float modifiedDose;

            @Override
            public void modifyDoseInLine(ProductID id, float dose) throws ProductNotInPrescriptionException {
                super.modifyDoseInLine(id, dose);
                modifiedProduct = id;
                modifiedDose = dose;
            }
        };
        prescription = recorded;
        startEdition();
        addMedicine();
        terminal.modifyDoseInLine(product, 2.0f);
        assertEquals(product, recorded.modifiedProduct);
        assertEquals(2.0f, recorded.modifiedDose);
    }

    // Eliminación y confirmación

    @Test
    void removeLineWithoutPrescriptionEdition() {
        assertThrows(ProceduralException.class, () -> terminal.removeLine(product));
    }

    @Test
    void removeLineProductNotInPrescription() throws Exception {
        startEdition();
        assertThrows(ProductNotInPrescriptionException.class, () -> terminal.removeLine(product));
    }

    @Test
    void removeLineWaitsForConfirmation() throws Exception {
        requestRemoval();
        assertTrue(prescription.getPrescriptionLines().containsKey(product));
        assertThrows(ProceduralException.class, () -> terminal.removeLine(product));
    }

    @Test
    void confirmDecisionWithoutPendingRemoval() throws Exception {
        startEdition();
        assertThrows(ProceduralException.class, () -> terminal.confirmDecision('y'));
    }

    @Test
    void confirmDecisionAcceptRemoval() throws Exception {
        requestRemoval();
        terminal.confirmDecision('y');
        assertTrue(prescription.getPrescriptionLines().isEmpty());
        assertThrows(ProceduralException.class, () -> terminal.confirmDecision('y'));
    }

    @Test
    void confirmDecisionCancelRemoval() throws Exception {
        requestRemoval();
        terminal.confirmDecision('n');
        assertTrue(prescription.getPrescriptionLines().containsKey(product));
        assertEquals(1, prescription.getPrescriptionLines().size());
        assertThrows(ProceduralException.class, () -> terminal.confirmDecision('y'));
    }

    // Fechas y cierre de la edición

    @Test
    void enterTreatmentEndingDateWithoutEdition() {
        assertThrows(ProceduralException.class, () -> terminal.enterTreatmentEndingDate(daysFromToday(7)));
    }

    @ParameterizedTest(name = "Fecha no válida, días desde hoy = {0}")
    @NullSource
    @ValueSource(ints = {-1, 0, 1})
    void enterTreatmentEndingDateInvalid(Integer days) throws Exception {
        startEdition();
        Date end = days == null ? null : daysFromToday(days);
        assertThrows(IncorrectEndingDateException.class, () -> terminal.enterTreatmentEndingDate(end));
    }

    @ParameterizedTest(name = "Fecha válida, días desde hoy = {0}")
    @ValueSource(ints = {2, 7})
    void enterTreatmentEndingDateSuccessfully(int days) throws Exception {
        startEdition();
        Date end = daysFromToday(days);
        terminal.enterTreatmentEndingDate(end);
        assertEquals(end, prescription.getEndDate());
        assertNotNull(prescription.getPrescDate());
        assertEquals(LocalDate.now(), prescription.getPrescDate().toInstant()
                .atZone(ZoneId.systemDefault()).toLocalDate());
        assertThrows(ProceduralException.class, () -> terminal.enterTreatmentEndingDate(end));
    }

    @Test
    void finishMedicalPrescriptionEditionWithoutDates() throws Exception {
        startEdition();
        terminal.finishMedicalPrescriptionEdition();
        assertThrows(ProceduralException.class, terminal::stampeeSignature);
        assertDoesNotThrow(() -> terminal.enterTreatmentEndingDate(daysFromToday(7)));
    }

    @Test
    void finishMedicalPrescriptionEditionSuccessfully() throws Exception {
        finishEdition();
        assertThrows(ProceduralException.class, () -> terminal.enterMedicalAssessInHistory(ASSESSMENT));
        assertThrows(ProceduralException.class, terminal::getLastDiagnTest);
    }

    // Firma y envío

    @Test
    void stampeeSignatureWithoutFinishingEdition() throws Exception {
        startEdition();
        terminal.enterTreatmentEndingDate(daysFromToday(7));
        terminal.setDoctorSignature(signature);
        assertThrows(ProceduralException.class, terminal::stampeeSignature);
    }

    @Test
    void stampeeSignatureWithoutDoctorSignature() throws Exception {
        finishEdition();
        assertThrows(eSignatureException.class, terminal::stampeeSignature);
    }

    @Test
    void stampeeSignatureSuccessfully() throws Exception {
        signPrescription();
        assertEquals(signature, prescription.geteSign());
    }

    @Test
    void stampeeSignatureAlreadySigned() throws Exception {
        signPrescription();
        assertThrows(ProceduralException.class, terminal::stampeeSignature);
    }

    @Test
    void sendHistoryAndPrescriptionWithoutSignature() throws Exception {
        finishEdition();
        assertThrows(ProceduralException.class, terminal::sendHistoryAndPrescription);
    }

    @Test
    void sendHistoryAndPrescriptionConnectionFails() throws Exception {
        signPrescription();
        terminal.setHealthNationalService(new SNSConnectionFails());
        assertThrows(ConnectException.class, terminal::sendHistoryAndPrescription);
    }

    @Test
    void sendHistoryAndPrescriptionPatientNotFound() throws Exception {
        signPrescription();
        terminal.setHealthNationalService(new SNSPatientNotFound());
        assertThrows(HealthCardIDException.class, terminal::sendHistoryAndPrescription);
    }

    @Test
    void sendHistoryAndPrescriptionIncorrectPrescription() throws Exception {
        signPrescription();
        terminal.setHealthNationalService(new SNSIncorrectPrescription());
        assertThrows(IncorrectMedicalPrescriptionException.class, terminal::sendHistoryAndPrescription);
    }

    @Test
    void sendHistoryAndPrescriptionNoPrescription() throws Exception {
        signPrescription();
        terminal.setHealthNationalService(new HealthNationalService() {
            @Override
            public MedicalHistory getMedicalHistory(HealthCardID patient) {
                throw new AssertionError("Unexpected history request");
            }

            @Override
            public MedicalPrescription getMedicalPrescription(HealthCardID patient, String illness) {
                throw new AssertionError("Unexpected prescription request");
            }

            @Override
            public MedicalPrescription sendHistoryAndPrescription(HealthCardID patient, MedicalHistory hce,
                                                                  String illness, MedicalPrescription p) throws AnyCurrentPrescriptionException {
                throw new AnyCurrentPrescriptionException("No active prescription was found.");
            }

            @Override
            public MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription p) {
                throw new AssertionError("Unexpected registration");
            }
        });
        assertThrows(AnyCurrentPrescriptionException.class, terminal::sendHistoryAndPrescription);
    }

    @Test
    void sendHistoryAndPrescriptionSuccessfully() throws Exception {
        signPrescription();
        var service = new SNSWorking() {
            boolean sent;

            @Override
            public MedicalPrescription sendHistoryAndPrescription(HealthCardID patient, MedicalHistory hce, String illness, MedicalPrescription p) {
                assertEquals(cip, patient);
                assertEquals(ILLNESS, illness);
                assertSame(history, hce);
                assertSame(prescription, p);
                sent = true;
                return p;
            }
        };
        terminal.setHealthNationalService(service);
        MedicalPrescription result = terminal.sendHistoryAndPrescription();
        assertTrue(service.sent);
        assertSame(prescription, result);
        assertEquals(signature, result.geteSign());
    }

    @Test
    void sendHistoryAndPrescriptionAlreadyValidated() throws Exception {
        validatePrescription();
        assertThrows(ProceduralException.class, terminal::sendHistoryAndPrescription);
    }

    // Agenda y fin de la revisión

    @Test
    void accessMedicalSchedulingWithoutValidation() throws Exception {
        signPrescription();
        assertThrows(ProceduralException.class, terminal::accessMedicalScheduling);
    }

    @Test
    void accessMedicalSchedulingConnectionFails() throws Exception {
        validatePrescription();
        terminal.setMedicalAppointmentScheduling(new MASConnectionFails());
        assertThrows(ConnectException.class, terminal::accessMedicalScheduling);
    }

    @Test
    void accessMedicalSchedulingSuccessfully() throws Exception {
        validatePrescription();
        assertDoesNotThrow(terminal::accessMedicalScheduling);
    }

    @Test
    void setNextRevisionWithoutAccessingScheduling() throws Exception {
        validatePrescription();
        assertThrows(ProceduralException.class, this::bookRevision);
    }

    @Test
    void setNextRevisionConnectionFails() throws Exception {
        openScheduling();
        terminal.setMedicalAppointmentScheduling(new MASConnectionFails());
        assertThrows(ConnectException.class, this::bookRevision);
    }

    @Test
    void setNextRevisionBadAppointment() throws Exception {
        openScheduling();
        terminal.setMedicalAppointmentScheduling(new MASBadAppointment());
        assertThrows(BadMedicalAppointmentException.class, this::bookRevision);
    }

    @Test
    void setNextRevisionSuccessfully() throws Exception {
        openScheduling();
        assertDoesNotThrow(this::bookRevision);
        assertThrows(ProceduralException.class, this::bookRevision);
    }

    @Test
    void finishRevisionSuccessfully() throws Exception {
        openScheduling();
        bookRevision();
        terminal.finishRevision();
        assertThrows(ProceduralException.class, terminal::getLastDiagnTest);
        assertThrows(ProceduralException.class, () -> terminal.enterMedicalAssessInHistory(ASSESSMENT));
        assertThrows(ProceduralException.class, terminal::accessMedicalScheduling);
        assertDoesNotThrow(this::startRevision);
    }
}
