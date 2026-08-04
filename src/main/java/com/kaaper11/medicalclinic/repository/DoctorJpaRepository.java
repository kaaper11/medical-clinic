package com.kaaper11.medicalclinic.repository;

import com.kaaper11.medicalclinic.entity.Doctor;
import com.kaaper11.medicalclinic.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorJpaRepository extends JpaRepository<Doctor, Long> {
    Optional<Doctor> findByUserEmail(String email);
}
