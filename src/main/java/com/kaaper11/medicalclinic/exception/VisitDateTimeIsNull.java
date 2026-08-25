package com.kaaper11.medicalclinic.exception;

import org.springframework.http.HttpStatus;

public class VisitDateTimeIsNull extends MedicalClinicException {
    public VisitDateTimeIsNull() {
        super(HttpStatus.CONFLICT, "Visit datetime is null");
    }
}
