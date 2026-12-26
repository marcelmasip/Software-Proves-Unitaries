package services;

import data.HealthCardID;

import org.IncorrectMedicalPrescriptionException;

public class SNSIncorrectPrescription implements HealthNationalService{
    @Override
    public MedicalHistory getMedicalHistory(HealthCardID cip){
        return new MedicalHistory(cip, 1234);
    }

    @Override
    public MedicalPrescription getMedicalPrescription(HealthCardID cip, String illness){
        return new MedicalPrescription(cip, 1234, illness);
    }

    @Override
    public MedicalPrescription sendHistoryAndPrescription(HealthCardID cip, History hce, String illness, MedicalPrescription mPresc) throws IncorrectMedicalPrescriptionException{
        throw new IncorrectMedicalPrescriptionException("Alguna dada és incorrecta.");
    }

    @Override
    public MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription ePresc){
        return ePresc;
    }
}
