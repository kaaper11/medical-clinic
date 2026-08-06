package com.kaaper11.medicalclinic.exception;

import org.springframework.http.HttpStatus;

public class VisitThatTimeAlreadyExists extends MedicalClinicException {
    public VisitThatTimeAlreadyExists() {
        super(HttpStatus.CONFLICT, "Visit that time already exists");
    }
}
