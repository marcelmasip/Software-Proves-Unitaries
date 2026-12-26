package services;

import data.HealthCardID;
import org.AnyCurrentPrescriptionException;

public class SNSNoPrescription implements HealthNationalService{

    @Override
    public MedicalHistory getMedicalHistory(HealthCardID cip){
        return new MedicalHistory(cip, 1234);
    }

    @Override
    public MedicalPrescription getMedicalPrescription(HealthCardID cip, String illness) throws AnyCurrentPrescriptionException{
        throw new AnyCurrentPrescriptionException("No s'ha trobat prescripció registrada per aquesta malaltia.");
    }

    @Override
    public MedicalPrescription sendHistoryAndPrescription(HealthCardID cip, History hce, String illness, MedicalPrescription mPresc){
        return mPresc;
    }

    @Override
    public MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription ePresc){
        return ePresc;
    }
}
