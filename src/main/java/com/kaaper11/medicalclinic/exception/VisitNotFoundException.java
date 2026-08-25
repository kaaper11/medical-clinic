package com.kaaper11.medicalclinic.exception;

import org.springframework.http.HttpStatus;

public class VisitNotFoundException extends MedicalClinicException {
    public VisitNotFoundException() {
        super(HttpStatus.NOT_FOUND, "Visit not found");
    }
}
