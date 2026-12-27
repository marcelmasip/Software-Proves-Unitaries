package medicalconsultation;

import data.*;
import org.*;
import java.util.Date;
import java.util.HashMap;

public class MedicalPrescription {      // A class that represents medical prescription
    private final HealthCardID cip;     // the healthcard ID of the patient
    private final int membShipNumb;     // the membership number of the family doctor
    private final String illness;       // illness associated
    private ePrescripCode prescCode;    // the prescription code
    private Date prescDate;             // the current date
    private Date endDate;               // the ending date for the new treatment
    private DigitalSignature eSign;     // the eSignature of the doctor

    // Its components, that is, the set of medical prescription lines
    static class PrescriptionLine{                  // Prescription line that contains the takingGuidelines (dMoment,duration,posology and instructions) and quantity
        private TakingGuideline takingGuideline;
        private int quantity;

        public PrescriptionLine (TakingGuideline takingGuideline, int quantity){
            this.takingGuideline = takingGuideline;
            this.quantity = quantity;
        }

        public TakingGuideline getTakingGuideline(){
            return takingGuideline;
        }
        public int getQuantity(){return quantity;}
    }

    private HashMap<ProductID, PrescriptionLine> prescriptionLines = new HashMap<>();               // Prescriptions Lines map that contains all the prescriptions lines.

    public MedicalPrescription (HealthCardID cip, int mSHn, String ill) throws IncorrectParametersException {
        if (cip == null){
            throw new IncorrectParametersException("CIP can not be null");
        } else if (mSHn <= 0){
            throw new IncorrectParametersException("Invalid membership number");
        } else if (ill == null || ill.isBlank()) {
            throw new IncorrectParametersException("ILLNESS can not be null");
        }

        // inicialize
        this.cip = cip;
        this.membShipNumb = mSHn;
        this.illness = ill;
        this.prescCode = null;
        this.prescDate = null;
        this.endDate = null;
        this.eSign = null;
    }

    // Makes some inicialization
    public void addLine(ProductID prodID, String[] instruct, int qt) throws ProductAlreadyInPrescriptionException, IncorrectTakingGuidelinesException {
        if (prodID == null){
            throw new IncorrectTakingGuidelinesException ("The PRODUCT ID can not be NULL");
        } else if (instruct == null){
            throw new IncorrectTakingGuidelinesException ("The INSTRUCTIONS can not be NULL");
        } else if (qt <= 0){
            throw new IncorrectTakingGuidelinesException ("The QUANTITY can not be NULL");
        }

        if (prescriptionLines.containsKey(prodID)) {
            throw new ProductAlreadyInPrescriptionException("The PRODUCT ID is already on the prescription");
        }

        TakingGuideline guideline;
        try {
            guideline = new TakingGuideline(
                    dayMoment.valueOf(instruct[0]),         // dMoment
                    Float.parseFloat(instruct[1]),          // duration
                    Float.parseFloat(instruct[2]),          // dose
                    Float.parseFloat(instruct[3]),          // freq
                    FqUnit.valueOf(instruct[4]),            // freqUnit
                    instruct[5]                             // instructions
            );
        } catch (IllegalArgumentException | NullPointerException e){
            throw new IncorrectTakingGuidelinesException("Incorrect format.");
        }

        PrescriptionLine line = new PrescriptionLine(guideline, qt);        // prescription line contains the guideline + quantity
        prescriptionLines.put(prodID, line);                                // add the new prescription line to the prescription
    }

    public void modifyDoseInLine(ProductID prodID, float newDose) throws ProductNotInPrescriptionException {
        PrescriptionLine line = prescriptionLines.get(prodID);
        if (line == null){
            throw new ProductNotInPrescriptionException("The PRODUCUT ID is NOT on the prescription");
        }
        line.getTakingGuideline().getPosology().setDose(newDose);
    }
    public void removeLine(ProductID prodID) throws ProductNotInPrescriptionException {
        PrescriptionLine line = prescriptionLines.get(prodID);
        if (line == null){
            throw new ProductNotInPrescriptionException("The PRODUCUT ID is NOT on the prescription");
        }
        prescriptionLines.remove(prodID);
    }

    // the getters and setters for some of the class members
    public int getMembShipNumb() {
        return membShipNumb;
    }

    public HealthCardID getCip(){
        return cip;
    }

    public String getIllness() {
        return illness;
    }

    public ePrescripCode getPrescCode() {
        return prescCode;
    }

    public void setPrescCode(ePrescripCode prescCode) {
        this.prescCode = prescCode;
    }

    public Date getPrescDate() {
        return prescDate;
    }

    public void setPrescDate(Date prescDate) {
        this.prescDate = prescDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public DigitalSignature geteSign() {
        return eSign;
    }

    public void seteSign(DigitalSignature eSign) {
        this.eSign = eSign;
    }

    public HashMap<ProductID, PrescriptionLine> getPrescriptionLines() {
        return prescriptionLines;
    }

    public void setPrescriptionLines(HashMap<ProductID, PrescriptionLine> prescriptionLines) {
        this.prescriptionLines = prescriptionLines;
    }
}