package medicalconsultation;

import data.HealthCardID;
import org.IncorrectParametersException;

public class MedicalHistory {           // A class that represents a medical history
    private final HealthCardID cip;     // the CIP of the patient
    private int membShipNumb;           // the membership number of the family doctor
    private String history;             // the diverse annotations in the patient’s HCE
    private MedicalReport lastMedicalReport;

    public MedicalHistory (HealthCardID cip, int memberShipNum) throws IncorrectParametersException {
        if (cip == null){
            throw new IncorrectParametersException("CIP can not be null");
        } else if (memberShipNum <= 0) {
            throw new IncorrectParametersException("Invalid membership number");
        }

        this.cip = cip;
        this.membShipNumb = memberShipNum;
        this.history = "";
    }

    // Makes some inicialization
    public void addMedicalHistoryAnnotations (String annot) {    // Adds new annotations to the patient history
        if (annot == null || annot.isBlank()){
            return;                         // nothing happens if annot is null
        }

        if (history == null){               // if there is no annotation
            history = annot;
        } else {
            history += "\n" + annot;        // concatenate the annotation
        }
    }

    public void setNewDoctor (int mshN){ // Modifies the family doctor for patient
        this.membShipNumb = mshN;
    }

    // the getters
    public int getMembShipNumb() {
        return membShipNumb;
    }

    public String getHistory() {
        return history;
    }

    public HealthCardID getCip() {
        return cip;
    }

    public MedicalReport getLastMedicalReport() {
        return lastMedicalReport;
    }

    public void setLastMedicalReport(MedicalReport lastMedicalReport) {
        this.lastMedicalReport = lastMedicalReport;
    }
}
