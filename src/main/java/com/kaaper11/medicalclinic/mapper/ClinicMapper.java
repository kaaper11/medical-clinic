package com.kaaper11.medicalclinic.mapper;

import com.kaaper11.medicalclinic.dto.ClinicDto;
import com.kaaper11.medicalclinic.entity.Clinic;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClinicMapper {
    ClinicDto clinicToClinicDto(Clinic clinic);
    Clinic clinicDtoToClinic(ClinicDto clinicDto);
}
