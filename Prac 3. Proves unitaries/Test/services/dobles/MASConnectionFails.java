package services.dobles;

import data.HealthCardID;
import services.MedicalAppointmentsScheduling;

import java.net.ConnectException;
import java.time.LocalTime;
import java.util.Date;

public class MASConnectionFails implements MedicalAppointmentsScheduling {
    @Override
    public void getCurrentMedicalScheduling() throws ConnectException {
        throw new ConnectException("Error de connexió");
    }

    @Override
    public void setNextRevision(Date d, LocalTime h, int mShN, HealthCardID cip, String illness) throws ConnectException{
        throw new ConnectException("Error de connexió");
    }
}
