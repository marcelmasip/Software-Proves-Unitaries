package medicalconsultation;

import data.DigitalSignature;
import data.HealthCardID;
import data.ProductID;
import org.*;
import java.net.ConnectException;
import java.time.LocalTime;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

import services.HealthNationalService;
import services.MedicalAppointmentsScheduling;


public class ConsultationTerminal {

    private MedicalHistory medicalHistory;
    private MedicalPrescription medicalPrescription;
    private HealthCardID cip;
    private String illness;
    private HealthNationalService hns;
    private MedicalAppointmentsScheduling scheduling;
    private MedicalReport lastReport;
    private ProductID pendingRemoval;
    private DigitalSignature doctorSignature;

    private boolean editingHistory = false;
    private boolean editingPrescription = false;
    private boolean treatmentDatesSet = false;
    private boolean prescriptionEdited = false;
    private boolean prescriptionSigned = false;
    private boolean prescriptionValidated = false;
    private boolean schedulingAccessed = false;
    private boolean revisionScheduled = false;
    private static final int MIN_TREATMENT_DAYS = 2; //2 dias para que la fecha no sea del pasado, actual, ni demasiado próxima

    public ConsultationTerminal(){
    }

    public void setHealthNationalService(HealthNationalService hns){
        this.hns = hns;
    }

    public void setMedicalAppointmentScheduling(MedicalAppointmentsScheduling scheduling){
        this.scheduling = scheduling;
    }

    public void setDoctorSignature(DigitalSignature doctorSignature) {
        this.doctorSignature = doctorSignature;
    }

// Input events
public void initRevision(HealthCardID cip, String illness)
        throws ConnectException, HealthCardIDException,
        AnyCurrentPrescriptionException {
    MedicalHistory history = hns.getMedicalHistory(cip);
    MedicalPrescription prescription = hns.getMedicalPrescription(cip, illness);
    this.cip = cip;
    this.illness = illness;
    this.medicalHistory = history;
    this.medicalPrescription = prescription;
    resetProgress();
    editingHistory = true;

}
public void getLastDiagnTest()
throws MedicalReportCorruptedException, ProceduralException {
    if (!editingHistory) {
        throw new ProceduralException(
                "The medical history is not open for editing.");
    }

    lastReport = medicalHistory.getLastMedicalReport();

    if (lastReport == null) {
        throw new MedicalReportCorruptedException(
                "The medical report is corrupted and cannot be opened.");
    }

    System.out.println(lastReport);
}

public void enterDiagnTestAssess(String assessTest) throws ProceduralException {
    if (!editingHistory) {
        throw new ProceduralException(
                "The medical history is not open for editing.");
    }

    if (lastReport == null) {
        throw new ProceduralException(
                "The diagnostic report has not been consulted.");
    }

    medicalHistory.addMedicalHistoryAnnotations(assessTest);
}

public void enterMedicalAssessInHistory(String assess) throws ProceduralException {
    if (!editingHistory) {
        throw new ProceduralException(
                "The medical history is not open for editing.");
    }

    medicalHistory.addMedicalHistoryAnnotations(assess);
}
public void initMedicalPrescriptionEdition() {
    if (editingHistory && !editingPrescription) {
        editingPrescription = true;
    }
}

public void enterMedicineWithGuidelines(ProductID prodID, String[] instruct,
                                        int qt) throws ProductAlreadyInPrescriptionException,
        IncorrectTakingGuidelinesException, IncorrectParametersException, ProceduralException {

    requireEditablePrescription();
    createMedPrescriptionLine(prodID, instruct, qt);

}

public void modifyDoseInLine(ProductID prodID, float newDose)
        throws ProductNotInPrescriptionException, ProceduralException {

    requireEditablePrescription();
    medicalPrescription.modifyDoseInLine(prodID,newDose);
}

public void removeLine(ProductID prodID) throws
        ProductNotInPrescriptionException, ProceduralException {

    requireEditablePrescription();

    if (!medicalPrescription.getPrescriptionLines().containsKey(prodID)) {
        throw new ProductNotInPrescriptionException(
                "The product is not included in the medical prescription.");
    }

    pendingRemoval = prodID;

    System.out.println("Do you want to remove this medicine? (y/n)");
}

public void confirmDecision(char y) throws ProceduralException {

    if (!editingPrescription) {
        throw new ProceduralException(
                "The medical prescription is not being edited.");
    }

    if (pendingRemoval == null) {
        throw new ProceduralException(
                "There is no pending removal.");
    }

    if (y == 'y' || y == 'Y') {
        try {
            medicalPrescription.removeLine(pendingRemoval);
        } catch (ProductNotInPrescriptionException e) {
            pendingRemoval = null;
            throw new ProceduralException(
                    "The pending product is no longer available.");
        }
    }

    pendingRemoval = null;

}

public void enterTreatmentEndingDate(Date date) throws
        IncorrectEndingDateException, ProceduralException {

    requireEditablePrescription();

    setPrescDateAndEndDate(date);

    treatmentDatesSet = true;
}

public void finishMedicalPrescriptionEdition() {
    if(editingPrescription && treatmentDatesSet){
        editingPrescription = false;
        editingHistory = false;
        prescriptionEdited = true;
    }
}

public void stampeeSignature()throws eSignatureException, ProceduralException {
    if (!prescriptionEdited || !treatmentDatesSet || prescriptionSigned) {
        throw new ProceduralException(
                "The prescription is not ready to be signed.");
    }

    if (doctorSignature == null) {
        throw new eSignatureException(
                "The doctor's digital signature is missing.");
    }

    medicalPrescription.seteSign(doctorSignature);

    prescriptionSigned = true;
}

public MedicalPrescription sendHistoryAndPrescription()
        throws ConnectException, HealthCardIDException,
        AnyCurrentPrescriptionException,
        IncorrectMedicalPrescriptionException, ProceduralException {

    if(!prescriptionEdited || !treatmentDatesSet || !prescriptionSigned || prescriptionValidated){
        throw new ProceduralException("The prescription can't be validated successfully.");
    }

    MedicalPrescription validated = hns.sendHistoryAndPrescription(cip, medicalHistory, illness, medicalPrescription);

    if(validated == null){
        throw new IncorrectMedicalPrescriptionException(
                "The HNS didn't return a prescription.");
    }

    medicalPrescription = validated;
    prescriptionValidated = true;
    return medicalPrescription;
}

public void accessMedicalScheduling()throws ConnectException, ProceduralException {
    if(!prescriptionEdited || !prescriptionValidated || revisionScheduled ){
        throw new ProceduralException("Cannot access medical scheduling");
    }
    scheduling.getCurrentMedicalScheduling();
    schedulingAccessed = true;
}

public void setNextRevision(Date d, LocalTime h, int mSHn,
                            HealthCardID cip, String ill)
        throws ConnectException,
        BadMedicalAppointmentException, ProceduralException {
    if(!prescriptionEdited || !schedulingAccessed || revisionScheduled){
        throw new ProceduralException("Cannot set next revision");
    }
        scheduling.setNextRevision(d, h, mSHn, cip, ill);
        revisionScheduled = true;
        schedulingAccessed = false;

}

public void finishRevision() {
    medicalHistory = null;
    medicalPrescription = null;
    cip = null;
    illness = null;
    resetProgress();

}
// internal operations

private void createMedPrescriptionLine(ProductID prodID,
                                       String[] instruct, int qt)
        throws ProductAlreadyInPrescriptionException,
        IncorrectTakingGuidelinesException, IncorrectParametersException {

        medicalPrescription.addLine(prodID, instruct, qt);

}

private void setPrescDateAndEndDate(Date date)
        throws IncorrectEndingDateException {
    if (date == null) {
        throw new IncorrectEndingDateException(
                "The treatment ending date cannot be null.");
    }

    Date currentDate = new Date();

    LocalDate today = currentDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    LocalDate endingDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

    if (endingDate.isBefore(today.plusDays(MIN_TREATMENT_DAYS))) {
        throw new IncorrectEndingDateException(
                "The treatment ending date is too early.");
    }

    medicalPrescription.setPrescDate(currentDate);
    medicalPrescription.setEndDate(date);

}

//CODE SMELL, DUPLICATED CODE, APLICAMOS EXTRACT METHOD:
private void requireEditablePrescription() throws ProceduralException {

    if (!editingPrescription || treatmentDatesSet) {
        throw new ProceduralException(
                "The medical prescription is not open for editing.");
    }

    if (pendingRemoval != null) {
        throw new ProceduralException(
                "There is a pending removal.");
    }
}

//APLICAMOS LO MISMO AQUI PARA USARLO EN initRevision y endRevision

private void resetProgress() {
        lastReport = null;
        pendingRemoval = null;
        editingHistory = false;
        editingPrescription = false;
        treatmentDatesSet = false;
        prescriptionEdited = false;
        prescriptionSigned = false;
        prescriptionValidated = false;
        schedulingAccessed = false;
        revisionScheduled = false;

    }

}

