package com.kaaper11.medicalclinic.dto;

import java.time.LocalDateTime;

public record VisitDto(
        Long id,
        LocalDateTime visitStartDate,
        LocalDateTime visitEndDate,
        Long patientId,
        Long doctorId
) {}
