package com.kaaper11.medicalclinic.service;

import com.kaaper11.medicalclinic.dto.PatientDto;
import com.kaaper11.medicalclinic.dto.UserDto;
import com.kaaper11.medicalclinic.entity.Patient;
import com.kaaper11.medicalclinic.entity.User;
import com.kaaper11.medicalclinic.enums.UserStatus;
import com.kaaper11.medicalclinic.exception.PatientNotFoundException;
import com.kaaper11.medicalclinic.mapper.PatientMapper;
import com.kaaper11.medicalclinic.mapper.UserMapper;
import com.kaaper11.medicalclinic.repository.PatientJpaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class PatientServiceTest {

    PatientService patientService;
    PatientMapper patientMapper;
    PatientJpaRepository patientJpaRepository;

    @BeforeEach
    void setUp() {
        this.patientJpaRepository = Mockito.mock(PatientJpaRepository.class);
        this.patientMapper = Mappers.getMapper(PatientMapper.class);
        ReflectionTestUtils.setField(patientMapper, "userMapper", Mappers.getMapper(UserMapper.class));
        this.patientService = new PatientService(patientJpaRepository, patientMapper);
    }

    @Test
    void getAllPatients_dataCorrect_patientsReturned() {
        //given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Patient patient = new Patient(1L, "idCard1", "11-11-1999", null, new ArrayList<>());
        user.setPatient(patient);
        patient.setUser(user);

        User user1 = new User(2L, "email1", "pass1", "Ktos1", "Kowal1",
                "1231", UserStatus.ACTIVE, null, null);
        Patient patient1 = new Patient(2L, "idCard2", "11-11-1998", null, new ArrayList<>());
        user1.setPatient(patient1);
        patient1.setUser(user1);

        List<Patient> patients = List.of(patient, patient1);
        when(patientJpaRepository.findAll()).thenReturn(patients);
        //when
        List<PatientDto> result = patientService.getAllPatients(0, 2);
        //then
        Assertions.assertAll(
                () -> Assertions.assertEquals(2, result.size()),
                () -> Assertions.assertEquals(1L, result.getFirst().id()),
                () -> Assertions.assertEquals(2L, result.getLast().id()),
                () -> Assertions.assertEquals("idCard1", result.getFirst().idCardNo()),
                () -> Assertions.assertEquals("idCard2", result.getLast().idCardNo()),
                () -> Assertions.assertEquals("11-11-1999", result.getFirst().birthday()),
                () -> Assertions.assertEquals("11-11-1998", result.getLast().birthday()),
                () -> Assertions.assertEquals(1L, result.getFirst().user().id()),
                () -> Assertions.assertEquals(2L, result.getLast().user().id()),
                () -> Assertions.assertEquals("email", result.getFirst().user().email()),
                () -> Assertions.assertEquals("email1", result.getLast().user().email()),
                () -> Assertions.assertEquals("pass", result.getFirst().user().password()),
                () -> Assertions.assertEquals("pass1", result.getLast().user().password()),
                () -> Assertions.assertEquals("Ktos", result.getFirst().user().firstName()),
                () -> Assertions.assertEquals("Ktos1", result.getLast().user().firstName()),
                () -> Assertions.assertEquals("Kowal", result.getFirst().user().lastName()),
                () -> Assertions.assertEquals("Kowal1", result.getLast().user().lastName()),
                () -> Assertions.assertEquals("123", result.getFirst().user().phoneNumber()),
                () -> Assertions.assertEquals("1231", result.getLast().user().phoneNumber())
        );
    }

    @Test
    void getPatientByEmail_dataCorrect_patientReturned() {
        //given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Patient patient = new Patient(1L, "idCard1", "11-11-1999", null, new ArrayList<>());
        user.setPatient(patient);
        patient.setUser(user);

        when(patientJpaRepository.findByUserEmail(user.getEmail())).thenReturn(Optional.of(patient));

        //when
        PatientDto patientDto = patientService.getPatientByEmail(user.getEmail());

        //then
        Assertions.assertAll(
                () -> Assertions.assertEquals(1L, patientDto.id()),
                () -> Assertions.assertEquals("idCard1", patientDto.idCardNo()),
                () -> Assertions.assertEquals("11-11-1999", patientDto.birthday()),
                () -> Assertions.assertEquals(1L, patientDto.user().id()),
                () -> Assertions.assertEquals("email", patientDto.user().email()),
                () -> Assertions.assertEquals("pass", patientDto.user().password()),
                () -> Assertions.assertEquals("Ktos", patientDto.user().firstName()),
                () -> Assertions.assertEquals("Kowal", patientDto.user().lastName()),
                () -> Assertions.assertEquals("123", patientDto.user().phoneNumber())
        );
    }

    @Test
    void addPatient_DataCorrect_patientReturned() {
        //given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Patient patient = new Patient(1L, "idCard1", "11-11-1999", null, new ArrayList<>());
        user.setPatient(patient);
        patient.setUser(user);

        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        PatientDto patientDto1 = new PatientDto(1L, "idCard1", "11-11-1999", userDto);

        when(patientJpaRepository.save(any(Patient.class))).thenReturn(patient);

        //when
        PatientDto patientDto = patientService.addPatient(patientDto1);

        //then
        Assertions.assertAll(
                () -> Assertions.assertEquals(1L, patientDto.id()),
                () -> Assertions.assertEquals("idCard1", patientDto.idCardNo()),
                () -> Assertions.assertEquals("11-11-1999", patientDto.birthday()),
                () -> Assertions.assertEquals(1L, patientDto.user().id()),
                () -> Assertions.assertEquals("email", patientDto.user().email()),
                () -> Assertions.assertEquals("pass", patientDto.user().password()),
                () -> Assertions.assertEquals("Ktos", patientDto.user().firstName()),
                () -> Assertions.assertEquals("Kowal", patientDto.user().lastName()),
                () -> Assertions.assertEquals("123", patientDto.user().phoneNumber())
        );
    }

    @Test
    void updatePatient_DataCorrect_patientReturned() {
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Patient patient = new Patient(1L, "idCard1", "11-11-1999", null, new ArrayList<>());
        user.setPatient(patient);
        patient.setUser(user);

        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        PatientDto patientDtoUpdate = new PatientDto(1L, "idCardNew", "11-11-2000", userDto);

        when(patientJpaRepository.findByUserEmail(user.getEmail())).thenReturn(Optional.of(patient));
        when(patientJpaRepository.save(patient)).thenReturn(patient);

        //when
        patientService.updatePatient("email", patientDtoUpdate);

        //then
        Assertions.assertAll(
                () -> Assertions.assertEquals(1L, patient.getId()),
                () -> Assertions.assertEquals("idCardNew", patient.getIdCardNo()),
                () -> Assertions.assertEquals("11-11-2000", patient.getBirthday()),
                () -> Assertions.assertEquals(1L, patient.getUser().getId()),
                () -> Assertions.assertEquals("email", patient.getUser().getEmail()),
                () -> Assertions.assertEquals("pass", patient.getUser().getPassword()),
                () -> Assertions.assertEquals("Ktos", patient.getUser().getFirstName()),
                () -> Assertions.assertEquals("Kowal", patient.getUser().getLastName()),
                () -> Assertions.assertEquals("123", patient.getUser().getPhoneNumber())
        );
    }


    @Test
    void deletePatient_dataCorrect_statusSetToInactiveAndSaved() {
        //given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Patient patient = new Patient(1L, "idCard1", "11-11-1999", null, new ArrayList<>());
        user.setPatient(patient);
        patient.setUser(user);

        when(patientJpaRepository.findByUserEmail("email")).thenReturn(Optional.of(patient));

        //when
        patientService.deletePatient("email");

        //then
        ArgumentCaptor<Patient> captor = ArgumentCaptor.forClass(Patient.class);
        Mockito.verify(patientJpaRepository).save(captor.capture());
        Patient saved = captor.getValue();

        Assertions.assertAll(
                () -> Assertions.assertEquals(UserStatus.INACTIVE, saved.getUser().getUserStatus()),
                () -> Assertions.assertEquals("email", saved.getUser().getEmail()),
                () -> Assertions.assertEquals(1L, saved.getId())
        );
    }

    @Test
    void deletePatient_dataCorrect_saveCalledExactlyOnce() {
        //given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Patient patient = new Patient(1L, "idCard1", "11-11-1999", null, new ArrayList<>());
        user.setPatient(patient);
        patient.setUser(user);

        when(patientJpaRepository.findByUserEmail("email")).thenReturn(Optional.of(patient));

        //when
        patientService.deletePatient("email");

        //then
        Assertions.assertAll(
                () -> Mockito.verify(patientJpaRepository, Mockito.times(1)).save(any(Patient.class)),
                () -> Mockito.verify(patientJpaRepository, Mockito.times(1)).findByUserEmail("email")
        );
    }


    @Test
    void updatePatient_dataCorrect_fieldsUpdatedAndSaved() {
        //given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Patient patient = new Patient(1L, "idCard1", "11-11-1999", null, new ArrayList<>());
        user.setPatient(patient);
        patient.setUser(user);

        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal", "123");
        PatientDto updatedDto = new PatientDto(1L, "idCardNew", "22-22-2000", userDto);

        when(patientJpaRepository.findByUserEmail("email")).thenReturn(Optional.of(patient));

        //when
        patientService.updatePatient("email", updatedDto);

        //then
        ArgumentCaptor<Patient> captor = ArgumentCaptor.forClass(Patient.class);
        Mockito.verify(patientJpaRepository).save(captor.capture());
        Patient saved = captor.getValue();

        Assertions.assertAll(
                () -> Assertions.assertEquals("idCardNew", saved.getIdCardNo()),
                () -> Assertions.assertEquals("22-22-2000", saved.getBirthday()),
                () -> Assertions.assertEquals(1L, saved.getId()),
                () -> Assertions.assertEquals("email", saved.getUser().getEmail())
        );
    }

    @Test
    void updatePatient_dataCorrect_saveCalledExactlyOnce() {
        //given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Patient patient = new Patient(1L, "idCard1", "11-11-1999", null, new ArrayList<>());
        user.setPatient(patient);
        patient.setUser(user);

        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal", "123");
        PatientDto updatedDto = new PatientDto(1L, "idCardNew", "22-22-2000", userDto);

        when(patientJpaRepository.findByUserEmail("email")).thenReturn(Optional.of(patient));

        //when
        patientService.updatePatient("email", updatedDto);

        //then
        Assertions.assertAll(
                () -> Mockito.verify(patientJpaRepository, Mockito.times(1)).save(any(Patient.class)),
                () -> Mockito.verify(patientJpaRepository, Mockito.times(1)).findByUserEmail("email")
        );
    }


    @Test
    void getPatientByEmail_patientNotFound_throwsPatientNotFoundException() {
        //given
        when(patientJpaRepository.findByUserEmail("brak@example.com"))
                .thenReturn(Optional.empty());

        //when
        PatientNotFoundException exception = Assertions.assertThrows(PatientNotFoundException.class,
                () -> patientService.getPatientByEmail("brak@example.com"));

        //then
        Assertions.assertAll(
                () -> Assertions.assertNotNull(exception),
                () -> Assertions.assertTrue(exception.getMessage().contains("brak@example.com"))
        );
    }

    @Test
    void deletePatient_patientNotFound_throwsPatientNotFoundException() {
        //given
        when(patientJpaRepository.findByUserEmail("brak@example.com"))
                .thenReturn(Optional.empty());

        //when
        PatientNotFoundException exception = Assertions.assertThrows(PatientNotFoundException.class,
                () -> patientService.getPatientByEmail("brak@example.com"));

        //then
        Assertions.assertAll(
                () -> Assertions.assertNotNull(exception),
                () -> Assertions.assertTrue(exception.getMessage().contains("brak@example.com"))
        );
    }

    @Test
    void updatePatient_patientNotFound_throwsPatientNotFoundException() {
        //given
        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        PatientDto updatedDto = new PatientDto(1L, "idCardNew", "22-22-2000", userDto);

        when(patientJpaRepository.findByUserEmail("brak@example.com"))
                .thenReturn(Optional.empty());

        //when
        PatientNotFoundException exception = Assertions.assertThrows(
                PatientNotFoundException.class,
                () -> patientService.updatePatient("brak@example.com", updatedDto)
        );

        //then
        Assertions.assertAll(
                () -> Assertions.assertNotNull(exception),
                () -> Assertions.assertTrue(exception.getMessage().contains("brak@example.com"))
        );
    }
}
