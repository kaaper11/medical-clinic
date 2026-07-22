package com.kaaper11.medicalclinic.service;

import com.kaaper11.medicalclinic.dto.PatientDto;
import com.kaaper11.medicalclinic.exception.PatientNotFoundException;
import com.kaaper11.medicalclinic.mapper.PatientMapper;
import com.kaaper11.medicalclinic.model.Patient;
import com.kaaper11.medicalclinic.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public List<PatientDto> getAllPatients() {
        return patientRepository.findAll().stream()
                .map(patientMapper::patientToPatientDto)
                .toList();
    }

    public PatientDto getPatientByEmail(String email) {
        return patientRepository.findByEmail(email)
                .map(patientMapper::patientToPatientDto)
                .orElseThrow(() -> new PatientNotFoundException(email));
    }

    public PatientDto addPatient(PatientDto patient) {
        Patient savedPatient = patientRepository.save(patientMapper.patientDtoToPatient(patient));
        return patientMapper.patientToPatientDto(savedPatient);
    }

    public void deletePatient(String email) {
        patientRepository.delete(email);
    }

    public void updatePatient(String email, PatientDto updatedPatient) {
        Patient patient = patientRepository.findByEmail(email)
                .orElseThrow(() -> new PatientNotFoundException(email));

        patient.setEmail(updatedPatient.email());
        patient.setPassword(updatedPatient.password());
        patient.setIdCardNo(updatedPatient.idCardNo());
        patient.setFirstName(updatedPatient.firstName());
        patient.setLastName(updatedPatient.lastName());
        patient.setPhoneNumber(updatedPatient.phoneNumber());
        patient.setBirthday(updatedPatient.birthday());
    }

    public void updatePassword(String email, String password) {
        Patient patient = patientRepository.findByEmail(email)
                .orElseThrow(() -> new PatientNotFoundException(email));

        patient.setPassword(password);
    }
}
