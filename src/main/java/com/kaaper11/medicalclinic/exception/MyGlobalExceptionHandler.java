package com.kaaper11.medicalclinic.exception;

import com.kaaper11.medicalclinic.dto.ErrorMessageDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MyGlobalExceptionHandler {

    @ExceptionHandler(MedicalClinicException.class)
    ResponseEntity<ErrorMessageDto> handleMedicalClinicException(MedicalClinicException e) {
        return ResponseEntity.status(e.getHttpStatus()).body(new ErrorMessageDto(e.getMessage()));
    }
}
