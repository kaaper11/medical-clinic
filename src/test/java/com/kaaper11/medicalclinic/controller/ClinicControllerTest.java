package com.kaaper11.medicalclinic.controller;

import com.kaaper11.medicalclinic.dto.ClinicDto;
import com.kaaper11.medicalclinic.service.ClinicService;
import com.kaaper11.medicalclinic.service.UserService;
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
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ClinicControllerTest {
    @Autowired
    MockMvc mockMvc;
    @MockitoBean
    ClinicService clinicService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllClinics_dataCorrect_clinicsReturned() throws Exception {
        // given
        ClinicDto clinicDto = new ClinicDto(1L, "name", "city", "15-000", "strret",
                10);
        ClinicDto clinicDto1 = new ClinicDto(2L, "name1", "city1", "15-001", "strre1",
                11);

        when(clinicService.getAllClinics(anyInt(), anyInt())).thenReturn(List.of(clinicDto, clinicDto1));

        // when i then
        mockMvc.perform(MockMvcRequestBuilders.get("/clinics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("name"))
                .andExpect(jsonPath("$[0].city").value("city"))
                .andExpect(jsonPath("$[0].zipCode").value("15-000"))
                .andExpect(jsonPath("$[0].street").value("strret"))
                .andExpect(jsonPath("$[0].number").value(10))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].name").value("name1"))
                .andExpect(jsonPath("$[1].city").value("city1"))
                .andExpect(jsonPath("$[1].zipCode").value("15-001"))
                .andExpect(jsonPath("$[1].street").value("strre1"))
                .andExpect(jsonPath("$[1].number").value(11));
    }

    @Test
    void getClinicById_dataCorrect_clinicReturned() throws Exception {
        // given
        ClinicDto clinicDto = new ClinicDto(1L, "name", "city", "15-000", "strret",
                10);
        when(clinicService.getClinicById(1L)).thenReturn(clinicDto);

        // when i then
        mockMvc.perform(MockMvcRequestBuilders.get("/clinics/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("name"))
                .andExpect(jsonPath("$.city").value("city"))
                .andExpect(jsonPath("$.zipCode").value("15-000"))
                .andExpect(jsonPath("$.street").value("strret"))
                .andExpect(jsonPath("$.number").value(10));
    }

    @Test
    void createClinic_dataCorrect_clinicReturned() throws Exception {
        // given
        ClinicDto clinicDto = new ClinicDto(1L, "name", "city", "15-000", "strret",
                10);
        when(clinicService.createClinic(any(ClinicDto.class))).thenReturn(clinicDto);

        // when i then
        mockMvc.perform(MockMvcRequestBuilders.post("/clinics")
                .content(objectMapper.writeValueAsString(clinicDto))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("name"))
                .andExpect(jsonPath("$.city").value("city"))
                .andExpect(jsonPath("$.zipCode").value("15-000"))
                .andExpect(jsonPath("$.street").value("strret"))
                .andExpect(jsonPath("$.number").value(10));
    }
}
