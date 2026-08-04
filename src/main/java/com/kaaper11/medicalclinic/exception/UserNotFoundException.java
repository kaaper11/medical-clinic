package com.kaaper11.medicalclinic.exception;

import org.springframework.http.HttpStatus;

public class UserNotFoundException extends MedicalClinicException {
    public UserNotFoundException(Long id) {
        super(HttpStatus.NOT_FOUND, "Patient with id " + id + " not found");
    }
}
