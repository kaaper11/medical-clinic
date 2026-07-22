package com.kaaper11.medicalclinic.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Getter
public class MedicalClinicException extends RuntimeException {
    private final HttpStatus httpStatus;
    private final LocalDateTime createdAt;

    public MedicalClinicException(HttpStatus httpStatus, String message) {
        super(message);
        this.httpStatus = httpStatus;
        this.createdAt = LocalDateTime.now();
    }
}
