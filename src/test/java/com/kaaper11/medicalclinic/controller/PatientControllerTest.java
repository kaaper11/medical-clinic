package com.kaaper11.medicalclinic.controller;

import com.kaaper11.medicalclinic.dto.PatientDto;
import com.kaaper11.medicalclinic.dto.UserDto;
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

import static org.mockito.ArgumentMatchers.any;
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
        when(patientService.getAllPatients()).thenReturn(patients);

        // then
        mockMvc.perform(MockMvcRequestBuilders.get("/patients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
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
                .andExpect(jsonPath("$.id").value(1));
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
                .andExpect(jsonPath("$.id").value(1));
    }
}
