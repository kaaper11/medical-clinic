package com.kaaper11.medicalclinic.dto;

public record UserDto(Long id,
                      String email,
                      String password,
                      String firstName,
                      String lastName,
                      String phoneNumber) {
}
