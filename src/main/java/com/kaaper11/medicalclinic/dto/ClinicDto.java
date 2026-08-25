package com.kaaper11.medicalclinic.dto;

public record ClinicDto(Long id,
                        String name,
                        String city,
                        String zipCode,
                        String street,
                        Integer number) {
}
