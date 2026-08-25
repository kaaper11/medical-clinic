package com.kaaper11.medicalclinic.exception;

import org.springframework.http.HttpStatus;

public class InvalidVisitDateException extends MedicalClinicException {
    public InvalidVisitDateException() {
        super(HttpStatus.CONFLICT, "Invalid Visit Date");
    }
}
