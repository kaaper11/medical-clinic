package com.kaaper11.medicalclinic.dto;

import com.kaaper11.medicalclinic.enums.Specialization;

import java.util.List;

public record DoctorDto(Long id,
                        Specialization specialization,
                        UserDto user,
                        List<ClinicDto> clinics) {
}
