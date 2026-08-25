package com.kaaper11.medicalclinic.dto;

public record PatientDto(Long id,
                         String idCardNo,
                         String birthday,
                         UserDto user) {
}