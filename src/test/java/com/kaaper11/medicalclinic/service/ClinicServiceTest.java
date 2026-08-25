package com.kaaper11.medicalclinic.service;

import com.kaaper11.medicalclinic.dto.ClinicDto;
import com.kaaper11.medicalclinic.entity.Clinic;
import com.kaaper11.medicalclinic.exception.ClinicNotFoundException;
import com.kaaper11.medicalclinic.mapper.ClinicMapper;
import com.kaaper11.medicalclinic.repository.ClinicJpaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ClinicServiceTest {

    ClinicMapper clinicMapper;
    ClinicJpaRepository clinicJpaRepository;
    ClinicService clinicService;

    @BeforeEach
    void setUp() {
        this.clinicJpaRepository = Mockito.mock(ClinicJpaRepository.class);
        this.clinicMapper = Mappers.getMapper(ClinicMapper.class);
        this.clinicService = new ClinicService(clinicMapper, clinicJpaRepository);
    }

    @Test
    void getAllClinics_dataCorrect_clinicsReturned() {
        // given
        Clinic clinic = new Clinic(1L, "Klinika Centralna", "Warszawa", "00-009",
                "Warszawska", 10);
        Clinic clinic1 = new Clinic(2L, "Klinika Centralna1", "Warszawa1", "00-019",
                "Warszawska1", 101);
        when(clinicJpaRepository.findAll()).thenReturn(List.of(clinic, clinic1));

        // when
        List<ClinicDto> clinicDtos = clinicService.getAllClinics(0, 2);

        // then
        Assertions.assertAll(
                () -> Assertions.assertEquals(2, clinicDtos.size()),
                () -> Assertions.assertEquals(1L, clinicDtos.getFirst().id()),
                () -> Assertions.assertEquals("Klinika Centralna", clinicDtos.getFirst().name()),
                () -> Assertions.assertEquals("Warszawa", clinicDtos.getFirst().city()),
                () -> Assertions.assertEquals("00-009", clinicDtos.getFirst().zipCode()),
                () -> Assertions.assertEquals("Warszawska", clinicDtos.getFirst().street()),
                () -> Assertions.assertEquals(10, clinicDtos.getFirst().number()),
                () -> Assertions.assertEquals(2L, clinicDtos.getLast().id()),
                () -> Assertions.assertEquals("Klinika Centralna1", clinicDtos.getLast().name()),
                () -> Assertions.assertEquals("Warszawa1", clinicDtos.getLast().city()),
                () -> Assertions.assertEquals("00-019", clinicDtos.getLast().zipCode()),
                () -> Assertions.assertEquals("Warszawska1", clinicDtos.getLast().street()),
                () -> Assertions.assertEquals(101, clinicDtos.getLast().number())
        );
    }

    @Test
    void getClinicById_dataCorrect_clinicReturned() {
        // when
        Clinic clinic = new Clinic(1L, "Klinika Centralna", "Warszawa", "00-009",
                "Warszawska", 10);
        when(clinicJpaRepository.findById(1L)).thenReturn(Optional.of(clinic));

        // when
        ClinicDto clinicDto = clinicService.getClinicById(1L);

        // then
        Assertions.assertAll(
                () -> Assertions.assertEquals(1L, clinicDto.id()),
                () -> Assertions.assertEquals("Klinika Centralna", clinicDto.name()),
                () -> Assertions.assertEquals("Warszawa", clinicDto.city()),
                () -> Assertions.assertEquals("00-009", clinicDto.zipCode()),
                () -> Assertions.assertEquals("Warszawska", clinicDto.street()),
                () -> Assertions.assertEquals(10, clinicDto.number())
        );
    }

    @Test
    void createClinic_dataCorrect_clinicReturned() {
        // when
        Clinic clinic = new Clinic(1L, "Klinika Centralna", "Warszawa", "00-009",
                "Warszawska", 10);
        ClinicDto clinicDto = new ClinicDto(1L, "Klinika Centralna", "Warszawa", "00-009",
                "Warszawska", 10);
        when(clinicJpaRepository.save(any(Clinic.class))).thenReturn(clinic);

        // when
        ClinicDto clinicDtoSaved = clinicService.createClinic(clinicDto);

        // then
        Assertions.assertAll(
                () -> Assertions.assertEquals(1L, clinicDtoSaved.id()),
                () -> Assertions.assertEquals("Klinika Centralna", clinicDtoSaved.name()),
                () -> Assertions.assertEquals("Warszawa", clinicDtoSaved.city()),
                () -> Assertions.assertEquals("00-009", clinicDtoSaved.zipCode()),
                () -> Assertions.assertEquals("Warszawska", clinicDtoSaved.street()),
                () -> Assertions.assertEquals(10, clinicDtoSaved.number())
        );
    }

    @Test
    void deleteClinicById_whenClinicExists_shouldDeleteClinic() {
        // given
        Clinic clinic = new Clinic(1L, "Klinika Centralna", "Warszawa", "00-009",
                "Warszawska", 10);
        when(clinicJpaRepository.findById(1L)).thenReturn(Optional.of(clinic));

        // when
        clinicService.deleteClinicById(1L);

        // then
        Assertions.assertAll(
                () -> verify(clinicJpaRepository, times(1)).findById(1L)
        );
    }

    @Test
    void getClinicById_whenClinicNotExists_shouldThrowClinicNotFoundException() {
        // given
        when(clinicJpaRepository.findById(1L)).thenReturn(Optional.empty());

        //when
        ClinicNotFoundException exception = Assertions.assertThrows(ClinicNotFoundException.class,
                () -> clinicService.getClinicById(1L));

        // then
        Assertions.assertAll(
                () -> Assertions.assertNotNull(exception),
                () -> Assertions.assertTrue(exception.getMessage().contains("1"))
        );
    }

    @Test
    void deleteClinicById_whenClinicNotExists_shouldThrowClinicNotFoundException() {
        when(clinicJpaRepository.findById(1L)).thenReturn(Optional.empty());

        // when
        ClinicNotFoundException exception = Assertions.assertThrows(ClinicNotFoundException.class,
                () -> clinicService.deleteClinicById(1L));

        // then
        Assertions.assertAll(
                () -> Assertions.assertNotNull(exception),
                () -> Assertions.assertTrue(exception.getMessage().contains("1"))
        );
    }
}
