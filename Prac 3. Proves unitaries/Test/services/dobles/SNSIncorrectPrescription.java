package services.dobles;

import data.HealthCardID;

import org.IncorrectMedicalPrescriptionException;
import org.IncorrectParametersException;
import services.HealthNationalService;
import medicalconsultation.MedicalHistory;
import medicalconsultation.MedicalPrescription;

public class SNSIncorrectPrescription implements HealthNationalService {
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
        }    }

    @Override
    public MedicalPrescription sendHistoryAndPrescription(HealthCardID cip, MedicalHistory hce, String illness, MedicalPrescription mPresc) throws IncorrectMedicalPrescriptionException{
        throw new IncorrectMedicalPrescriptionException("Alguna dada és incorrecta.");
    }

    @Override
    public MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription ePresc){
        return ePresc;
    }
}
