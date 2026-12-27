package services.dobles;

import data.HealthCardID;
import org.BadMedicalAppointmentException;
import services.MedicalAppointmentsScheduling;

import java.net.ConnectException;
import java.time.Instant;
import java.time.LocalTime;
import java.util.Date;

public class MASBadAppointment implements MedicalAppointmentsScheduling {

    private Date dataActual = Date.from(Instant.now());

    @Override
    public void getCurrentMedicalScheduling() throws ConnectException{
        System.out.println("Funcionament correcte.");
    }

    @Override
    public void setNextRevision(Date d, LocalTime h, int mShN, HealthCardID cip, String illness) throws BadMedicalAppointmentException {
        throw new BadMedicalAppointmentException("Alguna dada és incorrecta.");
    }
}
