package medicalconsultation;

import java.util.List;
import java.util.Map;

public class MedicalPrescription {      // A class that represents medical prescription
    private final HealthCardID cip;     // the healthcard ID of the patient
    private final int membShipNumb;     // the membership number of the family doctor
    private final String illness;       // illness associated
    private ePrescripCode prescCode;    // the prescription code
    private Date prescDate;             // the current date
    private Date endDate;               // the ending date for the new treatment
    private DigitalSignature eSign;     // the eSignature of the doctor

    // Its components, that is, the set of medical prescription lines
    public record PrescriptionLine(List<String> instructions, int quantity) {}

    private Map<ProductID, PrescriptionLine> prescriptionLines = new HashMap<>();

    public MedicalPrescription (HealthCardID cip, int mSHn, String ill) throws IncorrectParametersException {
        if (cip == null){
            throw new IncorrectParametersException("CIP can not be null");
        } else if (mSHn <= 0){
            throw new IncorrectParametersException("Invalid membership number");
        } else if (ill == null || ill.isBlank()) {
            throw new IncorrectParametersException("ILLNESS can not be null");
        }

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
        for (int i = 0; i < instruct.length; i++){
            prescriptionLines.put(prodID,new PrescriptionLine(instruct[i],qt));
        }
    }
    public void modifyDoseInLine(ProductID prodID, float newDose)
            throws ProductNotInPrescriptionException { . . . }
    public void removeLine(ProductID prodID)
            throws ProductNotInPrescriptionException { . . . }


    // the getters and setters for some of the class members
}