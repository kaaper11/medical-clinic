package com.kaaper11.medicalclinic.controller;

import com.kaaper11.medicalclinic.dto.DoctorDto;
import com.kaaper11.medicalclinic.dto.PageDto;
import com.kaaper11.medicalclinic.dto.UserDto;
import com.kaaper11.medicalclinic.enums.Specialization;
import com.kaaper11.medicalclinic.service.DoctorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class DoctorControllerTest {
    @Autowired
    MockMvc mockMvc;
    @MockitoBean
    DoctorService doctorService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllDoctors_dataCorrect_doctorsReturned() throws Exception {
        // given
        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        UserDto userDto1 = new UserDto(2L, "email1", "pass1", "Ktos1", "Kowal1",
                "1234");
        DoctorDto doctorDto = new DoctorDto(1L, Specialization.Cardiologist, userDto, new ArrayList<>());
        DoctorDto doctorDto1 = new DoctorDto(2L, Specialization.Dermatologist, userDto1, new ArrayList<>());
        PageDto<DoctorDto>

        List<DoctorDto> doctors = List.of(doctorDto, doctorDto1);
        when(doctorService.getAllDoctors(anyInt(), anyInt())).thenReturn(doctors);

        // when i then
        mockMvc.perform(MockMvcRequestBuilders.get("/doctors"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].specialization").value("Cardiologist"))
                .andExpect(jsonPath("$[0].user.id").value(1))
                .andExpect(jsonPath("$[0].user.email").value("email"))
                .andExpect(jsonPath("$[0].user.password").value("pass"))
                .andExpect(jsonPath("$[0].user.firstName").value("Ktos"))
                .andExpect(jsonPath("$[0].user.lastName").value("Kowal"))
                .andExpect(jsonPath("$[0].user.phoneNumber").value("123"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].specialization").value("Dermatologist"))
                .andExpect(jsonPath("$[1].user.id").value(2))
                .andExpect(jsonPath("$[1].user.email").value("email1"))
                .andExpect(jsonPath("$[1].user.password").value("pass1"))
                .andExpect(jsonPath("$[1].user.firstName").value("Ktos1"))
                .andExpect(jsonPath("$[1].user.lastName").value("Kowal1"))
                .andExpect(jsonPath("$[1].user.phoneNumber").value("1234"));
    }

    @Test
    void getDoctorByEmail_dataCorrect_doctorReturned() throws Exception {
        // given
        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        DoctorDto doctorDto = new DoctorDto(1L, Specialization.Cardiologist, userDto, new ArrayList<>());
        when(doctorService.getDoctorByEmail("email")).thenReturn(doctorDto);

        // when i then
        mockMvc.perform(MockMvcRequestBuilders.get("/doctors/{email}", "email"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.specialization").value("Cardiologist"))
                .andExpect(jsonPath("$.user.id").value(1))
                .andExpect(jsonPath("$.user.email").value("email"))
                .andExpect(jsonPath("$.user.password").value("pass"))
                .andExpect(jsonPath("$.user.firstName").value("Ktos"))
                .andExpect(jsonPath("$.user.lastName").value("Kowal"))
                .andExpect(jsonPath("$.user.phoneNumber").value("123"));
    }

    @Test
    void addDoctor_dataCorrect_doctorReturned() throws Exception {
        // given
        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        DoctorDto doctorDto = new DoctorDto(1L, Specialization.Cardiologist, userDto, new ArrayList<>());
        when(doctorService.addDoctor(doctorDto)).thenReturn(doctorDto);

        // when i then
        mockMvc.perform(MockMvcRequestBuilders.post("/doctors")
                        .content(objectMapper.writeValueAsString(doctorDto))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.specialization").value("Cardiologist"))
                .andExpect(jsonPath("$.user.id").value(1))
                .andExpect(jsonPath("$.user.email").value("email"))
                .andExpect(jsonPath("$.user.password").value("pass"))
                .andExpect(jsonPath("$.user.firstName").value("Ktos"))
                .andExpect(jsonPath("$.user.lastName").value("Kowal"))
                .andExpect(jsonPath("$.user.phoneNumber").value("123"));
    }

}
