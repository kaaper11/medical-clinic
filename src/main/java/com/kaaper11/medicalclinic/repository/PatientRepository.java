package com.kaaper11.medicalclinic.repository;

import com.kaaper11.medicalclinic.model.Patient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PatientRepository {
    private final List<Patient> patients;

    public List<Patient> findAll() {
        return List.copyOf(patients);
    }

    public Optional<Patient> findByEmail(String email) {
        return patients.stream()
                .filter(patient -> patient.getEmail().equals(email))
                .findFirst();
    }

    public Patient save(Patient patient) {
        patients.add(patient);
        return patient;
    }

    public void delete(String email) {
        patients.removeIf(patient -> patient.getEmail().equals(email));
    }

    public Optional<Patient> updateByEmail(Patient updatePatient) {
        return patients.stream()
                .filter(patient -> patient.getEmail().equals(updatePatient.getEmail()))
                .findFirst()
                .map(patient -> {
                    patients.set(patients.indexOf(patient), updatePatient);
                    return updatePatient;
                });
    }

    public Optional<Patient> updatePassword(String email, String password) {
        return patients.stream()
                .filter(patient -> patient.getEmail().equals(email))
                .findFirst()
                .map(patient -> {
                    patient.setPassword(password);
                    return patient;
                });
    }
}
