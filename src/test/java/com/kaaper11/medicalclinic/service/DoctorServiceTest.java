package com.kaaper11.medicalclinic.service;

import com.kaaper11.medicalclinic.dto.ClinicDto;
import com.kaaper11.medicalclinic.dto.DoctorDto;
import com.kaaper11.medicalclinic.dto.UserDto;
import com.kaaper11.medicalclinic.entity.Clinic;
import com.kaaper11.medicalclinic.entity.Doctor;
import com.kaaper11.medicalclinic.entity.User;
import com.kaaper11.medicalclinic.enums.Specialization;
import com.kaaper11.medicalclinic.enums.UserStatus;
import com.kaaper11.medicalclinic.exception.ClinicNotFoundException;
import com.kaaper11.medicalclinic.exception.DoctorNotFoundException;
import com.kaaper11.medicalclinic.mapper.ClinicMapper;
import com.kaaper11.medicalclinic.mapper.DoctorMapper;
import com.kaaper11.medicalclinic.repository.ClinicJpaRepository;
import com.kaaper11.medicalclinic.repository.DoctorJpaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class DoctorServiceTest {

    DoctorService doctorService;
    DoctorMapper doctorMapper;
    ClinicMapper clinicMapper;
    DoctorJpaRepository doctorJpaRepository;
    ClinicJpaRepository clinicJpaRepository;

    @BeforeEach
    public void setUp() {
        this.doctorJpaRepository = Mockito.mock(DoctorJpaRepository.class);
        this.clinicJpaRepository = Mockito.mock(ClinicJpaRepository.class);
        this.clinicMapper = Mappers.getMapper(ClinicMapper.class);
        this.doctorMapper = Mappers.getMapper(DoctorMapper.class);
        this.doctorService = new DoctorService(doctorMapper, clinicMapper, doctorJpaRepository, clinicJpaRepository);
    }

    @Test
    void getAllDoctors_dataCorrect_doctorsReturned() {
        //given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Doctor doctor = new Doctor(1L, Specialization.Cardiologist, null, new ArrayList<>(), new ArrayList<>());
        user.setDoctor(doctor);
        doctor.setUser(user);

        User user1 = new User(2L, "email1", "pass1", "Ktos1", "Kowal1",
                "1231", UserStatus.ACTIVE, null, null);
        Doctor doctor1 = new Doctor(2L, Specialization.Dermatologist, null, new ArrayList<>(), null);
        user1.setDoctor(doctor1);
        doctor1.setUser(user1);

        when(doctorJpaRepository.findAll()).thenReturn(List.of(doctor,doctor1));

        //when
        List<DoctorDto> doctors = doctorService.getAllDoctors(0, 2);

        //then
        Assertions.assertAll(
                () -> Assertions.assertEquals(2, doctors.size()),
                () -> Assertions.assertEquals(1L, doctors.getFirst().id()),
                () -> Assertions.assertEquals(2L, doctors.getLast().id()),
                () -> Assertions.assertEquals(Specialization.Cardiologist, doctors.getFirst().specialization()),
                () -> Assertions.assertEquals(Specialization.Dermatologist, doctors.getLast().specialization()),
                () -> Assertions.assertEquals(1L, doctors.getFirst().user().id()),
                () -> Assertions.assertEquals(2L, doctors.getLast().user().id()),
                () -> Assertions.assertEquals("email", doctors.getFirst().user().email()),
                () -> Assertions.assertEquals("email1", doctors.getLast().user().email()),
                () -> Assertions.assertEquals("pass", doctors.getFirst().user().password()),
                () -> Assertions.assertEquals("pass1", doctors.getLast().user().password()),
                () -> Assertions.assertEquals("Ktos", doctors.getFirst().user().firstName()),
                () -> Assertions.assertEquals("Ktos1", doctors.getLast().user().firstName()),
                () -> Assertions.assertEquals("Kowal", doctors.getFirst().user().lastName()),
                () -> Assertions.assertEquals("Kowal1", doctors.getLast().user().lastName()),
                () -> Assertions.assertEquals("123", doctors.getFirst().user().phoneNumber()),
                () -> Assertions.assertEquals("1231", doctors.getLast().user().phoneNumber())
                );
    }

    @Test
    void getDoctorByEmail_dataCorrect_doctorReturned() {
        //given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Doctor doctor = new Doctor(1L, Specialization.Cardiologist, null, new ArrayList<>(), new ArrayList<>());
        user.setDoctor(doctor);
        doctor.setUser(user);

        when(doctorJpaRepository.findByUserEmail(doctor.getUser().getEmail())).thenReturn(Optional.of(doctor));

        //when
        DoctorDto doctorDto = doctorService.getDoctorByEmail(doctor.getUser().getEmail());

        //then
        Assertions.assertAll(
                () -> Assertions.assertEquals(1L, doctorDto.id()),
                () -> Assertions.assertEquals(Specialization.Cardiologist, doctorDto.specialization()),
                () -> Assertions.assertEquals(1L, doctorDto.user().id()),
                () -> Assertions.assertEquals("email", doctorDto.user().email()),
                () -> Assertions.assertEquals("pass", doctorDto.user().password()),
                () -> Assertions.assertEquals("Ktos", doctorDto.user().firstName()),
                () -> Assertions.assertEquals("Kowal", doctorDto.user().lastName()),
                () -> Assertions.assertEquals("123", doctorDto.user().phoneNumber())
                );
    }

    @Test
    void addDoctor_dataCorrect_doctorReturned() {
        //given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Doctor doctor = new Doctor(1L, Specialization.Cardiologist, null, new ArrayList<>(), new ArrayList<>());
        user.setDoctor(doctor);
        doctor.setUser(user);

        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        DoctorDto doctorDto = new DoctorDto(1L, Specialization.Cardiologist, userDto, new ArrayList<>());

        when(doctorJpaRepository.save(any(Doctor.class))).thenReturn(doctor);

        //when
        DoctorDto savedDoctorDto = doctorService.addDoctor(doctorDto);

        //then
        Assertions.assertAll(
                () -> Assertions.assertEquals(1L, savedDoctorDto.id()),
                () -> Assertions.assertEquals(Specialization.Cardiologist, savedDoctorDto.specialization()),
                () -> Assertions.assertEquals(1L, savedDoctorDto.user().id()),
                () -> Assertions.assertEquals("email", savedDoctorDto.user().email()),
                () -> Assertions.assertEquals("pass", savedDoctorDto.user().password()),
                () -> Assertions.assertEquals("Ktos", savedDoctorDto.user().firstName()),
                () -> Assertions.assertEquals("Kowal", savedDoctorDto.user().lastName()),
                () -> Assertions.assertEquals("123", savedDoctorDto.user().phoneNumber())
        );
    }


    @Test
    void deleteDoctor_whenDoctorExists_shouldSetStatusInactiveAndSave() {
        // given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Doctor doctor = new Doctor(1L, Specialization.Cardiologist, null, new ArrayList<>(), new ArrayList<>());
        user.setDoctor(doctor);
        doctor.setUser(user);
        when(doctorJpaRepository.findByUserEmail("email"))
                .thenReturn(Optional.of(doctor));

        // when
        doctorService.deleteDoctor("email");

        // then
        ArgumentCaptor<Doctor> captor = ArgumentCaptor.forClass(Doctor.class);
        verify(doctorJpaRepository).save(captor.capture());
        Doctor saved = captor.getValue();

        Assertions.assertAll(
                () -> assertThat(saved.getUser().getUserStatus()).isEqualTo(UserStatus.INACTIVE),
                () -> verify(doctorJpaRepository, times(1)).save(saved)
        );
    }

    @Test
    void deleteDoctor_whenDoctorExists_shouldCallSaveExactlyOnce() {
        // given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Doctor doctor = new Doctor(1L, Specialization.Cardiologist, null, new ArrayList<>(), new ArrayList<>());
        user.setDoctor(doctor);
        doctor.setUser(user);
        when(doctorJpaRepository.findByUserEmail("doktor@example.com"))
                .thenReturn(Optional.of(doctor));

        // when
        doctorService.deleteDoctor("doktor@example.com");

        // then
        Assertions.assertAll(
                () -> verify(doctorJpaRepository, times(1)).save(any(Doctor.class)),
                () -> verify(doctorJpaRepository, times(1)).findByUserEmail("doktor@example.com")
        );
    }

    @Test
    void updateDoctor_whenDoctorActive_shouldUpdateFieldsAndSave() {
        // given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Doctor doctor = new Doctor(1L, Specialization.Cardiologist, null, new ArrayList<>(), new ArrayList<>());
        user.setDoctor(doctor);
        doctor.setUser(user);
        ClinicDto clinicDto = new ClinicDto(1L, "Klinika Centralna", "Warszawa", "00-009",
                "Warszawska", 10);
        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        DoctorDto updatedDto = new DoctorDto(1L, Specialization.Dermatologist, userDto, List.of(clinicDto));

        when(doctorJpaRepository.findByUserEmail("email")).thenReturn(Optional.of(doctor));

        // when
        doctorService.updateDoctor("email", updatedDto);

        // then
        ArgumentCaptor<Doctor> captor = ArgumentCaptor.forClass(Doctor.class);
        verify(doctorJpaRepository).save(captor.capture());
        Doctor saved = captor.getValue();

        Assertions.assertAll(
                () -> assertThat(saved.getSpecialization()).isEqualTo(Specialization.Dermatologist),
                () -> assertThat(saved.getClinics().size()).isEqualTo(1),
                () -> assertThat(saved.getClinics().get(0).getName()).isEqualTo("Klinika Centralna")
        );
    }

    @Test
    void updateDoctor_whenDoctorActive_shouldCallSaveOnce() {
        // given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Doctor doctor = new Doctor(1L, Specialization.Cardiologist, null, new ArrayList<>(), new ArrayList<>());
        user.setDoctor(doctor);
        doctor.setUser(user);
        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        DoctorDto updatedDto = new DoctorDto(1L, Specialization.Dermatologist, userDto, List.of());

        when(doctorJpaRepository.findByUserEmail("doktor@example.com"))
                .thenReturn(Optional.of(doctor));

        // when
        doctorService.updateDoctor("doktor@example.com", updatedDto);

        // then
        Assertions.assertAll(
                () -> verify(doctorJpaRepository, times(1)).save(any(Doctor.class)),
                () -> verify(doctorJpaRepository, times(1)).findByUserEmail("doktor@example.com")
        );
    }

    @Test
    void assignClinicToDoctor_whenBothExistAndActive_shouldAddClinicAndSave() {
        // given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Doctor doctor = new Doctor(1L, Specialization.Cardiologist, null, new ArrayList<>(), new ArrayList<>());
        user.setDoctor(doctor);
        doctor.setUser(user);
        Clinic clinic = new Clinic(1L, "Klinika Centralna", "Warszawa", "00-009",
                "Warszawska", 10);

        when(doctorJpaRepository.findByUserEmail("email")).thenReturn(Optional.of(doctor));
        when(clinicJpaRepository.findById(1L)).thenReturn(Optional.of(clinic));

        // when
        doctorService.assignClinicToDoctor("email", 1L);

        // then
        ArgumentCaptor<Doctor> captor = ArgumentCaptor.forClass(Doctor.class);
        verify(doctorJpaRepository).save(captor.capture());

        Assertions.assertAll(
                () -> assertThat(captor.getValue().getClinics().getFirst().getName())
                        .isEqualTo("Klinika Centralna"),
                () -> assertThat(captor.getValue().getClinics().getFirst().getId()).isEqualTo(1L),
                () -> assertThat(captor.getValue().getClinics().getFirst().getCity()).isEqualTo("Warszawa"),
                () -> assertThat(captor.getValue().getClinics().getFirst().getStreet()).isEqualTo("Warszawska"),
                () -> assertThat(captor.getValue().getClinics().getFirst().getZipCode()).isEqualTo("00-009"),
                () -> assertThat(captor.getValue().getClinics().getFirst().getNumber()).isEqualTo(10),
                () -> assertThat(captor.getValue().getClinics().size()).isEqualTo(1)
        );
    }

    @Test
    void getPatientByEmail_doctorNotFound_throwsDoctorNotFoundException() {
        //given
        when(doctorJpaRepository.findByUserEmail("brak@example.com"))
                .thenReturn(Optional.empty());

        //when
        DoctorNotFoundException exception = Assertions.assertThrows(DoctorNotFoundException.class,
                () -> doctorService.getDoctorByEmail("brak@example.com"));

        //then
        Assertions.assertAll(
                () -> Assertions.assertNotNull(exception),
                () -> Assertions.assertTrue(exception.getMessage().contains("brak@example.com"))
        );
    }

    @Test
    void deleteDoctor_doctorNotFound_throwsDoctorNotFoundException() {
        //given
        when(doctorJpaRepository.findByUserEmail("brak@example.com"))
                .thenReturn(Optional.empty());

        //when
        DoctorNotFoundException exception = Assertions.assertThrows(DoctorNotFoundException.class,
                () -> doctorService.deleteDoctor("brak@example.com"));

        //then
        Assertions.assertAll(
                () -> Assertions.assertNotNull(exception),
                () -> Assertions.assertTrue(exception.getMessage().contains("brak@example.com"))
        );
    }

    @Test
    void updateDoctor_doctorNotFound_throwsDoctorNotFoundException() {
        //given
        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        DoctorDto doctorDto = new DoctorDto(1L, Specialization.Cardiologist, userDto, new ArrayList<>());
        when(doctorJpaRepository.findByUserEmail("brak@example.com"))
                .thenReturn(Optional.empty());

        //when
        DoctorNotFoundException exception = Assertions.assertThrows(DoctorNotFoundException.class,
                () -> doctorService.updateDoctor("brak@example.com", doctorDto));

        //then
        Assertions.assertAll(
                () -> Assertions.assertNotNull(exception),
                () -> Assertions.assertTrue(exception.getMessage().contains("brak@example.com"))
        );
    }

    @Test
    void assignClinicToDoctor_doctorNotFound_throwsDoctorNotFoundException() {
        //given
        when(doctorJpaRepository.findByUserEmail("brak@example.com"))
                .thenReturn(Optional.empty());

        //when
        DoctorNotFoundException exception = Assertions.assertThrows(DoctorNotFoundException.class,
                () -> doctorService.assignClinicToDoctor("brak@example.com", 1L));

        //then
        Assertions.assertAll(
                () -> Assertions.assertNotNull(exception),
                () -> Assertions.assertTrue(exception.getMessage().contains("brak@example.com"))
        );
    }


    @Test
    void assignClinicToDoctor_clinicNotFound_throwsClinicNotFoundException() {
        //given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        Doctor doctor = new Doctor(1L, Specialization.Cardiologist, null, new ArrayList<>(), new ArrayList<>());
        user.setDoctor(doctor);
        doctor.setUser(user);
        when(doctorJpaRepository.findByUserEmail("brak@example.com"))
                .thenReturn(Optional.of(doctor));
        when(clinicJpaRepository.findById(anyLong()))
                .thenReturn(Optional.empty());

        //when
        ClinicNotFoundException exception = Assertions.assertThrows(ClinicNotFoundException.class,
                () -> doctorService.assignClinicToDoctor("brak@example.com", 1L));

        //then
        Assertions.assertAll(
                () -> Assertions.assertNotNull(exception),
                () -> Assertions.assertTrue(exception.getMessage().contains("1"))
        );
    }
}
