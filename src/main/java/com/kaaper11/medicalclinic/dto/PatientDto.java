package com.kaaper11.medicalclinic.dto;

public record PatientDto(String email,
                         String password,
                         String idCardNo,
                         String firstName,
                         String lastName,
                         String phoneNumber,
                         String birthday) {
}
