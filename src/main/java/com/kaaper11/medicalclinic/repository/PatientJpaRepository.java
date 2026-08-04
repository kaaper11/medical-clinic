package com.kaaper11.medicalclinic.repository;

import com.kaaper11.medicalclinic.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientJpaRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByUserEmail(String email);
}