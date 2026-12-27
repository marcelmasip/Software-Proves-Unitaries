package services.dobles;

import data.HealthCardID;
import services.MedicalAppointmentsScheduling;

import java.time.LocalTime;
import java.util.Date;

public class MASWorks implements MedicalAppointmentsScheduling {

    @Override
    public void getCurrentMedicalScheduling(){
        System.out.println("Cites registrades: ------");
    }

    @Override
    public void setNextRevision(Date d, LocalTime h, int mShN, HealthCardID cip, String illness){
        System.out.println("Funcionament correcte.");
    }
}
