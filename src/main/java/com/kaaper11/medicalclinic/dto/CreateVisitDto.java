package com.kaaper11.medicalclinic.dto;

import java.time.LocalDateTime;

public record CreateVisitDto(
        LocalDateTime visitStartDate,
        LocalDateTime visitEndDate,
        Long doctorId
) {}