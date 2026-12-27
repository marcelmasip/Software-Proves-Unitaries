package medicalconsultation;

import data.HealthCardID;
import org.IncorrectParametersException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

public class MedicalReportTest {

    private HealthCardID cip;
    private MedicalReport report;

    @BeforeEach
    void setup() throws Exception{
        cip = new HealthCardID("1234567890abcdef");
        report = new MedicalReport(cip, 1234, "Resfriado");
    }

    @Test
    public void testValuesAreInitialized(){
        assertEquals(1234, report.getMembShipNumb());
        assertEquals("Resfriado", report.getIllness());
        assertEquals("", report.getNameTech());
        assertEquals("", report.getResultsAssesm());
        assertEquals("", report.getOtherObserv());
        assertNull(report.getResultsGraphic());
    }

    @Test
    public void testRejectsIncorrectParameters(){
        assertThrows(IncorrectParametersException.class, ()-> new MedicalReport(null, 1234, "Resfriado"));
        assertThrows(IncorrectParametersException.class, ()-> new MedicalReport(cip, 0, "Resfriado"));
        assertThrows(IncorrectParametersException.class, ()-> new MedicalReport(cip, -1234, "Resfriado"));
        assertThrows(IncorrectParametersException.class, ()-> new MedicalReport(cip, 1234, null));
        assertThrows(IncorrectParametersException.class, ()-> new MedicalReport(cip, 1234, ""));

    }

    @Test
    public void testSettersChangeValues(){
        report.setNameTech("Nadie");
        report.setResultsAssesm("Normal results");
        report.setOtherObserv("None");

        assertEquals("Nadie", report.getNameTech());
        assertEquals("Normal results", report.getResultsAssesm());
        assertEquals("None", report.getOtherObserv());
    }

    @Test
    public void testGraphicCanBeAdded(){
        Graphics graphic = new BufferedImage(1,1, BufferedImage.TYPE_INT_RGB).createGraphics();
        report.setResultsGraphic(graphic);

        assertSame(graphic, report.getResultsGraphic());
    }
}
