package com.kaaper11.medicalclinic.exception;

import org.springframework.http.HttpStatus;

public class VisitInPastException extends MedicalClinicException {
    public VisitInPastException() {
      super(HttpStatus.CONFLICT, "Visit is in the past");
    }
}
