package services.dobles;

import data.HealthCardID;
import services.HealthNationalService;
import medicalconsultation.MedicalHistory;
import medicalconsultation.MedicalPrescription;
import org.IncorrectParametersException;

public class SNSWorking implements HealthNationalService {

    @Override
    public MedicalHistory getMedicalHistory(HealthCardID cip){
        try {
            return new MedicalHistory(cip, 1234);
        } catch(IncorrectParametersException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public MedicalPrescription getMedicalPrescription(HealthCardID cip, String illness){
        try {
            return new MedicalPrescription(cip, 1234, illness);
        } catch(IncorrectParametersException e){
            throw new AssertionError(e);
        }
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
