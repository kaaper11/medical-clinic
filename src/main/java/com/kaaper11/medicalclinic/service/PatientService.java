package com.kaaper11.medicalclinic.service;

import com.kaaper11.medicalclinic.dto.PatientDto;
import com.kaaper11.medicalclinic.enums.UserStatus;
import com.kaaper11.medicalclinic.exception.PatientNotFoundException;
import com.kaaper11.medicalclinic.mapper.PatientMapper;
import com.kaaper11.medicalclinic.entity.Patient;
import com.kaaper11.medicalclinic.repository.PatientJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientJpaRepository patientJpaRepository;
    private final PatientMapper patientMapper;


    public List<PatientDto> getAllPatients(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("user.email"));
        return patientJpaRepository.findAll(pageable).stream()
                .filter(patient -> patient.getUser().getUserStatus() == UserStatus.ACTIVE)
                .map(patientMapper::patientToPatientDto)
                .toList();
    }


    public PatientDto getPatientByEmail(String email) {
        return patientJpaRepository.findByUserEmail(email)
                .filter(patient -> patient.getUser().getUserStatus() == UserStatus.ACTIVE)
                .map(patientMapper::patientToPatientDto)
                .orElseThrow(() -> new PatientNotFoundException(email));
    }


    public PatientDto addPatient(PatientDto patientDto) {

        Patient patient = patientMapper.patientDtoToPatient(patientDto);

        Patient savedPatient = patientJpaRepository.save(patient);

        return patientMapper.patientToPatientDto(savedPatient);
    }


    public void deletePatient(String email) {

        Patient patient = patientJpaRepository.findByUserEmail(email)
                .orElseThrow(() -> new PatientNotFoundException(email));

        patient.getUser().setUserStatus(UserStatus.INACTIVE);
        patientJpaRepository.save(patient);
    }


    public void updatePatient(String email, PatientDto updatedPatient) {

        Patient patient = patientJpaRepository.findByUserEmail(email)
                .map(patient1 -> {
                    if (patient1.getUser().getUserStatus() == UserStatus.INACTIVE) {
                        throw new PatientNotFoundException(email);
                    }
                    return patient1;
                })
                .orElseThrow(() -> new PatientNotFoundException(email));

        patient.setIdCardNo(updatedPatient.idCardNo());
        patient.setBirthday(updatedPatient.birthday());

        patientJpaRepository.save(patient);
    }
}