package com.kaaper11.medicalclinic.mapper;

import com.kaaper11.medicalclinic.dto.DoctorDto;
import com.kaaper11.medicalclinic.entity.Doctor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DoctorMapper {
    DoctorDto doctorToDoctorDto(Doctor doctor);
    Doctor doctorDtoToDoctor(DoctorDto doctorDto);
}
