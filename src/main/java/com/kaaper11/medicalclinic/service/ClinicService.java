package com.kaaper11.medicalclinic.service;

import com.kaaper11.medicalclinic.dto.ClinicDto;
import com.kaaper11.medicalclinic.entity.Clinic;
import com.kaaper11.medicalclinic.exception.ClinicNotFoundException;
import com.kaaper11.medicalclinic.mapper.ClinicMapper;
import com.kaaper11.medicalclinic.repository.ClinicJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class ClinicService {
    private final ClinicMapper clinicMapper;
    private final ClinicJpaRepository clinicJpaRepository;

    public List<ClinicDto> getAllClinics(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name"));
        return clinicJpaRepository.findAll(pageable).stream()
                .map(clinicMapper::clinicToClinicDto)
                .toList();
    }

    public ClinicDto getClinicById(Long id) {
        return clinicJpaRepository.findById(id)
                .map(clinicMapper::clinicToClinicDto)
                .orElseThrow(() -> new ClinicNotFoundException(id));
    }

    public ClinicDto createClinic(ClinicDto clinicDto) {
        Clinic clinic = clinicMapper.clinicDtoToClinic(clinicDto);
        Clinic savedClinic = clinicJpaRepository.save(clinic);
        return clinicMapper.clinicToClinicDto(savedClinic);
    }

    public void deleteClinicById(Long id) {
        Clinic clinic = clinicJpaRepository.findById(id)
                        .orElseThrow(() -> new ClinicNotFoundException(id));

        clinicJpaRepository.delete(clinic);
    }
}
