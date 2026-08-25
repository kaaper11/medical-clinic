package com.kaaper11.medicalclinic.repository;

import com.kaaper11.medicalclinic.entity.Visit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface VisitJpaRepository extends JpaRepository<Visit, Long> {
    List<Visit> findByPatientId(Long patientId);

    boolean existsByDoctorIdAndVisitEndDateAfterAndVisitStartDateBefore(Long doctorId, LocalDateTime visitStartDate, LocalDateTime visitEndDate);
}
