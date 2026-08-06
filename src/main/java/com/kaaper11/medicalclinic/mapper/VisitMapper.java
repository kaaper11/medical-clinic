package com.kaaper11.medicalclinic.mapper;

import com.kaaper11.medicalclinic.dto.CreateVisitDto;
import com.kaaper11.medicalclinic.dto.VisitDto;
import com.kaaper11.medicalclinic.dto.VisitResponseDto;
import com.kaaper11.medicalclinic.entity.Visit;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VisitMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "patient", ignore = true)
    @Mapping(target = "doctor", ignore = true)
    Visit mapCreateVisitDtoToVisit(CreateVisitDto dto);


    @Mapping(target = "patientId", source = "patient.id")
    @Mapping(target = "doctorId", source = "doctor.id")
    VisitDto mapVisitToVisitDto(Visit visit);

    @Mapping(target = "patientId", source = "patient.id")
    @Mapping(target = "doctorId", source = "doctor.id")
    VisitResponseDto mapToResponseDto(Visit visit);
}