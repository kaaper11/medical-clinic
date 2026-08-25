package com.kaaper11.medicalclinic.service;

import com.kaaper11.medicalclinic.dto.DoctorDto;
import com.kaaper11.medicalclinic.dto.PageDto;
import com.kaaper11.medicalclinic.entity.Clinic;
import com.kaaper11.medicalclinic.entity.Doctor;
import com.kaaper11.medicalclinic.enums.UserStatus;
import com.kaaper11.medicalclinic.exception.ClinicNotFoundException;
import com.kaaper11.medicalclinic.exception.DoctorNotFoundException;
import com.kaaper11.medicalclinic.mapper.ClinicMapper;
import com.kaaper11.medicalclinic.mapper.DoctorMapper;
import com.kaaper11.medicalclinic.repository.ClinicJpaRepository;
import com.kaaper11.medicalclinic.repository.DoctorJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorMapper doctorMapper;
    private final ClinicMapper clinicMapper;
    private final DoctorJpaRepository doctorJpaRepository;
    private final ClinicJpaRepository clinicJpaRepository;

    public PageDto<DoctorDto> getAllDoctors(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("user.email"));

         List<DoctorDto> doctorDtos = doctorJpaRepository.findAll(pageable).stream()
                                        .filter(doctor -> doctor.getUser().getUserStatus() == UserStatus.ACTIVE)
                                        .map(doctorMapper::doctorToDoctorDto)
                                        .toList();
         return new PageDto<>(doctorDtos, pageable.getPageNumber(), pageable.getPageSize(), pageable.);
    }

    public DoctorDto getDoctorByEmail(String email) {
        return doctorJpaRepository.findByUserEmail(email)
                .filter(doctor -> doctor.getUser().getUserStatus() == UserStatus.ACTIVE)
                .map(doctorMapper::doctorToDoctorDto)
                .orElseThrow(() -> new DoctorNotFoundException(email));
    }


    public DoctorDto addDoctor(DoctorDto doctorDto) {

        Doctor doctor = doctorMapper.doctorDtoToDoctor(doctorDto);

        Doctor savedDoctor = doctorJpaRepository.save(doctor);

        return doctorMapper.doctorToDoctorDto(savedDoctor);
    }


    public void deleteDoctor(String email) {

        Doctor doctor = doctorJpaRepository.findByUserEmail(email)
                .orElseThrow(() -> new DoctorNotFoundException(email));

        doctor.getUser().setUserStatus(UserStatus.INACTIVE);
        doctorJpaRepository.save(doctor);
    }


    public void updateDoctor(String email, DoctorDto updatedDoctor) {

        Doctor doctor = doctorJpaRepository.findByUserEmail(email)
                .map(doctor1 -> {
                    if(doctor1.getUser().getUserStatus() == UserStatus.INACTIVE) {
                        throw new DoctorNotFoundException(email);
                    }
                    return doctor1;
                })
                .orElseThrow(() -> new DoctorNotFoundException(email));

        doctor.setClinics(updatedDoctor.clinics()
                .stream()
                .map(clinicMapper::clinicDtoToClinic)
                .toList());
        doctor.setSpecialization(updatedDoctor.specialization());

        doctorJpaRepository.save(doctor);
    }

    public void assignClinicToDoctor(String email, Long clinicId) {

        Doctor doctor = doctorJpaRepository.findByUserEmail(email)
                .map(doctor1 -> {
                    if(doctor1.getUser().getUserStatus() == UserStatus.INACTIVE) {
                        throw new DoctorNotFoundException(email);
                    }
                    return doctor1;
                })
                .orElseThrow(() -> new DoctorNotFoundException(email));

        Clinic clinic = clinicJpaRepository.findById(clinicId)
                .orElseThrow(() -> new ClinicNotFoundException(clinicId));

        doctor.getClinics().add(clinic);

        doctorJpaRepository.save(doctor);
    }
}
