package services.dobles;

import data.HealthCardID;
import org.AnyCurrentPrescriptionException;
import org.IncorrectParametersException;
import services.HealthNationalService;
import medicalconsultation.MedicalHistory;
import medicalconsultation.MedicalPrescription;

public class SNSNoPrescription implements HealthNationalService {

    @Override
    public MedicalHistory getMedicalHistory(HealthCardID cip){
        try {
            return new MedicalHistory(cip, 1234);
        } catch(IncorrectParametersException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public MedicalPrescription getMedicalPrescription(HealthCardID cip, String illness) throws AnyCurrentPrescriptionException{
        throw new AnyCurrentPrescriptionException("No s'ha trobat prescripció registrada per aquesta malaltia.");
    }

    @Override
    public MedicalPrescription sendHistoryAndPrescription(HealthCardID cip, MedicalHistory hce, String illness, MedicalPrescription mPresc){
        return mPresc;
    }

    @Override
    public MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription ePresc){
        return ePresc;
    }
}
