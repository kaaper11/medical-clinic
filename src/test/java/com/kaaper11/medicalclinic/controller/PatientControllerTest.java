package com.kaaper11.medicalclinic.controller;

import com.kaaper11.medicalclinic.dto.PatientDto;
import com.kaaper11.medicalclinic.dto.UserDto;
import com.kaaper11.medicalclinic.exception.PatientNotFoundException;
import com.kaaper11.medicalclinic.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class PatientControllerTest {
    @Autowired
    MockMvc mockMvc;
    @MockitoBean
    PatientService patientService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllPatients_dataCorrect_patientsReturned() throws Exception {
        // given
        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        PatientDto patientDto = new PatientDto(1L, "idCard1", "11-11-1999", userDto);

        UserDto userDto1 = new UserDto(2L, "email1", "pass1", "Ktos1", "Kowal1",
                "1234");
        PatientDto patientDto1 = new PatientDto(2L, "idCard2", "11-12-1999", userDto1);

        List<PatientDto> patients = List.of(patientDto, patientDto1);
        when(patientService.getAllPatients(anyInt(), anyInt())).thenReturn(patients);

        // then
        mockMvc.perform(MockMvcRequestBuilders.get("/patients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].idCardNo").value("idCard1"))
                .andExpect(jsonPath("$[0].birthday").value("11-11-1999"))
                .andExpect(jsonPath("$[0].user.id").value(1))
                .andExpect(jsonPath("$[0].user.email").value("email"))
                .andExpect(jsonPath("$[0].user.password").value("pass"))
                .andExpect(jsonPath("$[0].user.firstName").value("Ktos"))
                .andExpect(jsonPath("$[0].user.lastName").value("Kowal"))
                .andExpect(jsonPath("$[0].user.phoneNumber").value("123"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].idCardNo").value("idCard2"))
                .andExpect(jsonPath("$[1].birthday").value("11-12-1999"))
                .andExpect(jsonPath("$[1].user.id").value(2))
                .andExpect(jsonPath("$[1].user.email").value("email1"))
                .andExpect(jsonPath("$[1].user.password").value("pass1"))
                .andExpect(jsonPath("$[1].user.firstName").value("Ktos1"))
                .andExpect(jsonPath("$[1].user.lastName").value("Kowal1"))
                .andExpect(jsonPath("$[1].user.phoneNumber").value("1234"));
    }

    @Test
    void addPatient_dataCorrect_patientReturned() throws Exception {
        // given
        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        PatientDto patientDto = new PatientDto(1L, "idCard1", "11-11-1999", userDto);

        when(patientService.addPatient(any(PatientDto.class))).thenReturn(patientDto);

        // when then
        mockMvc.perform(MockMvcRequestBuilders.post("/patients")
                .content(objectMapper.writeValueAsString(patientDto))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.idCardNo").value("idCard1"))
                .andExpect(jsonPath("$.birthday").value("11-11-1999"))
                .andExpect(jsonPath("$.user.id").value(1))
                .andExpect(jsonPath("$.user.email").value("email"))
                .andExpect(jsonPath("$.user.password").value("pass"))
                .andExpect(jsonPath("$.user.firstName").value("Ktos"))
                .andExpect(jsonPath("$.user.lastName").value("Kowal"))
                .andExpect(jsonPath("$.user.phoneNumber").value("123"));
    }

    @Test
    void getPatientByEmail_dataCorrect_patientReturned() throws Exception {
        // given
        UserDto userDto = new UserDto(1L, "email@wp.pl", "pass", "Ktos", "Kowal",
                "123");
        PatientDto patientDto = new PatientDto(1L, "idCard1", "11-11-1999", userDto);

        when(patientService.getPatientByEmail(any())).thenReturn(patientDto);

        // when then
        mockMvc.perform(MockMvcRequestBuilders.get("/patients/{email}", "email@wp.pl"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.idCardNo").value("idCard1"))
                .andExpect(jsonPath("$.birthday").value("11-11-1999"))
                .andExpect(jsonPath("$.user.id").value(1))
                .andExpect(jsonPath("$.user.email").value("email@wp.pl"))
                .andExpect(jsonPath("$.user.password").value("pass"))
                .andExpect(jsonPath("$.user.firstName").value("Ktos"))
                .andExpect(jsonPath("$.user.lastName").value("Kowal"))
                .andExpect(jsonPath("$.user.phoneNumber").value("123"));
    }

    @Test
    void getPatientByEmail_dataIncorrect_ExceptionResponse() throws Exception {
        // given
        String email = "email@wp.pl";
        when(patientService.getPatientByEmail(anyString())).thenThrow(new PatientNotFoundException(email));

        // when then
        mockMvc.perform(MockMvcRequestBuilders.get("/patients/{email}", email))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Patient with email email@wp.pl not found"));
    }

    @Test
    void deletePatient_dataIncorrect_ExceptionResponse() throws Exception {
        // given
        String email = "email@wp.pl";
        doThrow(new PatientNotFoundException(email)).when(patientService).deletePatient(any());

        // when then
        mockMvc.perform(MockMvcRequestBuilders.delete("/patients/{email}", email))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Patient with email email@wp.pl not found"));
    }

    @Test
    void updatePatient_dataIncorrect_ExceptionResponse() throws Exception {
        // given
        UserDto userDto = new UserDto(1L, "email@wp.pl", "pass", "Ktos", "Kowal",
                "123");
        PatientDto patientDto = new PatientDto(1L, "idCard1", "11-11-1999", userDto);
        String email = "email@wp.pl";
        doThrow(new PatientNotFoundException(email)).when(patientService).updatePatient(anyString(),
                any(PatientDto.class));

        // when then
        mockMvc.perform(MockMvcRequestBuilders.put("/patients/{email}", email)
                        .content(objectMapper.writeValueAsString(patientDto))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Patient with email email@wp.pl not found"));
    }
}
