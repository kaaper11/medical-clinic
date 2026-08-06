package com.kaaper11.medicalclinic.exception;

import org.springframework.http.HttpStatus;

public class PatientNotFoundException extends MedicalClinicException {
    public PatientNotFoundException(String email) {
        super(HttpStatus.NOT_FOUND, "Patient with email " + email + " not found");
    }

    public PatientNotFoundException() {
        super(HttpStatus.NOT_FOUND, "Patient not found");
    }
}
