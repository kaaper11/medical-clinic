package com.kaaper11.medicalclinic.exception;

import org.springframework.http.HttpStatus;

public class VisitInPastException extends MedicalClinicException {
    public VisitInPastException(Long id) {
      super(HttpStatus.CONFLICT, "Visit with id " + id + " is in the past");
    }
}
