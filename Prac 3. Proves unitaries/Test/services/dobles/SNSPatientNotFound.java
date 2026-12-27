package services.dobles;

import data.HealthCardID;
import org.HealthCardIDException;
import services.HealthNationalService;
import medicalconsultation.MedicalHistory;
import medicalconsultation.MedicalPrescription;

public class SNSPatientNotFound implements HealthNationalService {

    @Override
    public MedicalHistory getMedicalHistory(HealthCardID cip) throws HealthCardIDException {
        throw new HealthCardIDException("Identificador no registrat.");
    }

    @Override
    public MedicalPrescription getMedicalPrescription(HealthCardID cip, String illness) throws HealthCardIDException{
        throw new HealthCardIDException("Identificador no registrat.");
    }

    @Override
    public MedicalPrescription sendHistoryAndPrescription(HealthCardID cip, MedicalHistory hce, String illness, MedicalPrescription mPresc) throws HealthCardIDException{
        throw new HealthCardIDException("Identificador no registrat.");
    }

    @Override
    public MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription ePresc) throws HealthCardIDException{
        throw new HealthCardIDException("Identificador no registrat.");
    }
}
