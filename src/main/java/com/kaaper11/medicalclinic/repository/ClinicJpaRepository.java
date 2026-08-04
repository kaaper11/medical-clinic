package com.kaaper11.medicalclinic.repository;

import com.kaaper11.medicalclinic.entity.Clinic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClinicJpaRepository extends JpaRepository<Clinic, Long> {

}
