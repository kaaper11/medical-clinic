package com.kaaper11.medicalclinic.exception;

import org.springframework.http.HttpStatus;

public class ClinicNotFoundException extends MedicalClinicException{
    public ClinicNotFoundException(Long id) {
        super(HttpStatus.NOT_FOUND, "Clinic with id " + id + " not found");
    }
}
