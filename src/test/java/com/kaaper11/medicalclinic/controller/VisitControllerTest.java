package com.kaaper11.medicalclinic.controller;

import com.kaaper11.medicalclinic.dto.CreateVisitDto;
import com.kaaper11.medicalclinic.dto.VisitDto;
import com.kaaper11.medicalclinic.dto.VisitResponseDto;
import com.kaaper11.medicalclinic.service.VisitService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;

import static org.hamcrest.Matchers.nullValue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class VisitControllerTest {
    @Autowired
    MockMvc mockMvc;
    @MockitoBean
    VisitService visitService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createVisit_dataCorrect_visitReturned() throws Exception {
        // given
        VisitDto visitDto = new VisitDto(1L, LocalDateTime.of(2026, 8, 30, 14,
                30), LocalDateTime.of(2026, 8, 30, 15, 30), null,
                1L);
        when(visitService.addVisit(any(CreateVisitDto.class))).thenReturn(visitDto);

        // when i then
        mockMvc.perform(MockMvcRequestBuilders.post("/visits")
                        .content(objectMapper.writeValueAsString(visitDto))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.visitStartDate").value("2026-08-30T14:30:00"))
                .andExpect(jsonPath("$.visitEndDate").value("2026-08-30T15:30:00"))
                .andExpect(jsonPath("$.patientId").value(nullValue()))
                .andExpect(jsonPath("$.doctorId").value(1L));
    }

    @Test
    void bookVisit_dataCorrect_visitResponseReturned() throws Exception {
        // given
        VisitResponseDto visitResponseDto = new VisitResponseDto(1L, LocalDateTime.of(2026, 8, 30, 14,
                30), LocalDateTime.of(2026, 8, 30, 15, 30), 1L,
                1L);

        when(visitService.bookVisit(anyLong(), anyLong())).thenReturn(visitResponseDto);

        // when i then
        mockMvc.perform(MockMvcRequestBuilders.put("/visits/{visitId}/book/{patientId}", 1L, 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.visitStartDate").value("2026-08-30T14:30:00"))
                .andExpect(jsonPath("$.visitEndDate").value("2026-08-30T15:30:00"))
                .andExpect(jsonPath("$.patientId").value(1L))
                .andExpect(jsonPath("$.doctorId").value(1L));
    }

    @Test
    void getVisit_dataCorrect_visitsByPatientResponseReturned() throws Exception {
        VisitResponseDto visitResponseDto = new VisitResponseDto(1L, LocalDateTime.of(2026, 8, 30, 14,
                30), LocalDateTime.of(2026, 8, 30, 15, 30), 1L,
                1L);
        VisitResponseDto visitResponseDto1 = new VisitResponseDto(2L, LocalDateTime.of(2026, 9, 30, 14,
                30), LocalDateTime.of(2026, 9, 30, 15, 30), 1L,
                1L);

        when(visitService.getVisitsByPatientId(anyLong())).thenReturn(List.of(visitResponseDto, visitResponseDto1));

        // when i then
        mockMvc.perform(MockMvcRequestBuilders.get("/visits/{patientId}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].visitStartDate").value("2026-08-30T14:30:00"))
                .andExpect(jsonPath("$[0].visitEndDate").value("2026-08-30T15:30:00"))
                .andExpect(jsonPath("$[0].patientId").value(1L))
                .andExpect(jsonPath("$[0].doctorId").value(1L))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].visitStartDate").value("2026-09-30T14:30:00"))
                .andExpect(jsonPath("$[1].visitEndDate").value("2026-09-30T15:30:00"))
                .andExpect(jsonPath("$[1].patientId").value(1L))
                .andExpect(jsonPath("$[1].doctorId").value(1L));

    }
}
