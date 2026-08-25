package com.kaaper11.medicalclinic.exception;

import org.springframework.http.HttpStatus;

public class DoctorNotFoundException extends MedicalClinicException{
    public DoctorNotFoundException(String email) {
        super(HttpStatus.NOT_FOUND, "Doctor with email " + email + " not found");
    }

    public DoctorNotFoundException() {
        super(HttpStatus.NOT_FOUND, "Doctor not found");
    }
}
