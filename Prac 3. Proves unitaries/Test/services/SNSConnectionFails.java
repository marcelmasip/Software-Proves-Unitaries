package services;

import data.HealthCardID;

import java.net.ConnectException;

public class SNSConnectionFails implements HealthNationalService{
    @Override
    public MedicalHistory getMedicalHistory(HealthCardID cip) throws ConnectException {
        throw new ConnectException("Error de connexió.");
    }

    @Override
    public MedicalPrescription getMedicalPrescription(HealthCardID cip, String illness) throws ConnectException{
        throw new ConnectException("Error de connexió.");
    }

    @Override
    public MedicalPrescription sendHistoryAndPrescription(HealthCardID cip, History hce, String illness, MedicalPrescription mPresc) throws ConnectException{
        throw new ConnectException("Error de connexió.");
    }

    @Override
    public MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription ePresc) throws ConnectException{
        throw new ConnectException("Error de connexió.");
    }
}
