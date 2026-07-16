package com.kaaper11.medicalclinic.service;

import com.kaaper11.medicalclinic.exception.PatientNotFoundException;
import com.kaaper11.medicalclinic.model.Patient;
import com.kaaper11.medicalclinic.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient getPatientByEmail(String email) {
        return patientRepository.findByEmail(email)
                .orElseThrow(PatientNotFoundException::new);
    }

    public Patient addPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public void deletePatient(String email) {
        patientRepository.delete(email);
    }

    public Patient updatePatient(Patient patient) {
        return patientRepository.updateByEmail(patient)
                .orElseThrow(PatientNotFoundException::new);
    }

    public Patient updatePassword(String email, String password) {
        return patientRepository.updatePassword(email, password)
                .orElseThrow(PatientNotFoundException::new);
    }
}
