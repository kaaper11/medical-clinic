package com.kaaper11.medicalclinic.exception;

public class PatientNotFoundException extends RuntimeException {
    public PatientNotFoundException() {
        super("Patient not found!");
    }
}
