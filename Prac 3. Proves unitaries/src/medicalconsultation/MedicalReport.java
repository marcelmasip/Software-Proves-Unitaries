package medicalconsultation;

import data.HealthCardID;
import org.IncorrectParametersException;
import java.awt.Graphics;

public class MedicalReport {                // A class that represents a medical report
    private final HealthCardID cip;         // the healthcard ID of the patient
    private String nameTech;                // The name of the technician who realize the test
    private final int membShipNumb;         // the membership number of the family doctor who asked for the diagnostic test
    private final String illness;           // illness associated
    private String resultsAssesm;           // laboratory technician’s textual assessments
    private Graphics resultsGraphic;        // Graphic information regarding the medical test, to be added optionally
    private String otherObserv;             // Other proper observations

    public MedicalReport (HealthCardID cip, int mSHn, String ill) throws IncorrectParametersException {
        if (cip == null ){
            throw new IncorrectParametersException ("CIP can not be NULL");
        } else if (mSHn <= 0){
            throw new IncorrectParametersException("Invalid membership number");
        } else if (ill == null || ill.isBlank()){
            throw new IncorrectParametersException ("Illness can not be NULL");
        }

        this.cip = cip;
        this.nameTech = "";
        this.membShipNumb = mSHn;
        this.illness = ill;
        this.resultsAssesm = "";
        this.resultsGraphic = null;
        this.otherObserv = "";
    }

    // the getters and setters for some of the class members
    public String getNameTech() {
        return nameTech;
    }

    public void setNameTech(String nameTech) {
        this.nameTech = nameTech;
    }

    public int getMembShipNumb() {
        return membShipNumb;
    }

    public String getIllness() {
        return illness;
    }

    public String getResultsAssesm() {
        return resultsAssesm;
    }

    public void setResultsAssesm(String resultsAssesm) {
        this.resultsAssesm = resultsAssesm;
    }

    public Graphics getResultsGraphic() {
        return resultsGraphic;
    }

    public void setResultsGraphic(Graphics resultsGraphic) {
        this.resultsGraphic = resultsGraphic;
    }

    public String getOtherObserv() {
        return otherObserv;
    }

    public void setOtherObserv(String otherObserv) {
        this.otherObserv = otherObserv;
    }
}

