package com.kaaper11.medicalclinic.exception;

import org.springframework.http.HttpStatus;

public class VisitBookedException extends MedicalClinicException {
    public VisitBookedException() {
        super(HttpStatus.CONFLICT, "Visit booked");
    }
}
