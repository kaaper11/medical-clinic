package com.kaaper11.medicalclinic.mapper;

import com.kaaper11.medicalclinic.dto.PatientDto;
import com.kaaper11.medicalclinic.entity.Patient;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface PatientMapper {
    Patient patientDtoToPatient(PatientDto patientDto);

    PatientDto patientToPatientDto(Patient patient);
}
