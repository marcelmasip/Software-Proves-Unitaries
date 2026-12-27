package org;

public class MedicalReportCorruptedException extends Exception {
    public MedicalReportCorruptedException(String message){
        super(message);
    }
    // "The medical report is corrupted and cannot be opened."
}