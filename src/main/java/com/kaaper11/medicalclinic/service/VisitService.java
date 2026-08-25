package com.kaaper11.medicalclinic.service;

import com.kaaper11.medicalclinic.dto.CreateVisitDto;
import com.kaaper11.medicalclinic.dto.VisitDto;
import com.kaaper11.medicalclinic.dto.VisitResponseDto;
import com.kaaper11.medicalclinic.entity.Doctor;
import com.kaaper11.medicalclinic.entity.Patient;
import com.kaaper11.medicalclinic.entity.Visit;
import com.kaaper11.medicalclinic.enums.UserStatus;
import com.kaaper11.medicalclinic.exception.*;
import com.kaaper11.medicalclinic.mapper.VisitMapper;
import com.kaaper11.medicalclinic.repository.DoctorJpaRepository;
import com.kaaper11.medicalclinic.repository.PatientJpaRepository;
import com.kaaper11.medicalclinic.repository.VisitJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VisitService {

    private final VisitMapper visitMapper;
    private final VisitJpaRepository visitJpaRepository;
    private final PatientJpaRepository patientRepository;
    private final DoctorJpaRepository doctorRepository;


    @Transactional
    public VisitDto addVisit(CreateVisitDto dto) {
        if (dto.visitStartDate() == null || dto.visitEndDate() == null) {
            throw new VisitDateTimeIsNull();
        }

        if (dto.visitStartDate().isAfter(dto.visitEndDate())) {
            throw new InvalidVisitDateException();
        }

        if (dto.visitStartDate().isBefore(LocalDateTime.now())) {
            throw new VisitInPastException();
        }

        Doctor doctor = doctorRepository.findById(dto.doctorId())
                .map(doctor1 -> {
                    if(doctor1.getUser().getUserStatus() == UserStatus.INACTIVE) {
                        throw new DoctorNotFoundException();
                    }
                    return doctor1;
                })
                .orElseThrow(DoctorNotFoundException::new);

//        doctorRepository.delete(doctor);

        boolean exists = visitJpaRepository.existsByDoctorIdAndVisitEndDateAfterAndVisitStartDateBefore(
                doctor.getId(),
                dto.visitStartDate(),
                dto.visitEndDate()
        );

        if (exists) {
            throw new VisitThatTimeAlreadyExists();
        }

        Visit visit = new Visit();
        visit.setVisitStartDate(dto.visitStartDate());
        visit.setVisitEndDate(dto.visitEndDate());
        visit.setDoctor(doctor);
        visit.setPatient(null);

        Visit savedVisit = visitJpaRepository.save(visit);

        return visitMapper.mapVisitToVisitDto(savedVisit);
    }


    @Transactional
    public VisitResponseDto bookVisit(Long visitId, Long patientId) {
        Visit visit = visitJpaRepository.findById(visitId)
                .orElseThrow(VisitNotFoundException::new);

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(PatientNotFoundException::new);

        doctorRepository.findById(visit.getDoctor().getId())
                .map(doctor1 -> {
                    if(doctor1.getUser().getUserStatus() == UserStatus.INACTIVE) {
                        throw new DoctorNotFoundException();
                    }
                    return doctor1;
                });

        if (visit.getVisitStartDate().isBefore(LocalDateTime.now())) {
            throw new VisitInPastException();
        }

        if (visit.getPatient() != null) {
            throw new VisitBookedException();
        }

        visit.setPatient(patient);
        Visit savedVisit = visitJpaRepository.save(visit);

        return visitMapper.mapToResponseDto(savedVisit);
    }

    @Transactional
    public List<VisitResponseDto> getVisitsByPatientId(Long patientId) {
        patientRepository.findById(patientId)
                .orElseThrow(PatientNotFoundException::new);

        List<Visit> visits = visitJpaRepository.findByPatientId(patientId);
        return visits.stream()
                .map(visitMapper::mapToResponseDto)
                .toList();
    }
}