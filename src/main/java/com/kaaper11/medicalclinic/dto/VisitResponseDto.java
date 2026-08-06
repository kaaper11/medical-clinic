package com.kaaper11.medicalclinic.dto;

import java.time.LocalDateTime;

public record VisitResponseDto(
        Long id,
        LocalDateTime visitStartDate,
        LocalDateTime visitEndDate,
        Long patientId,
        Long doctorId
) {}
