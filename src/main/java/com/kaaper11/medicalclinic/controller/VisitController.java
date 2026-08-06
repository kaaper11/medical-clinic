package com.kaaper11.medicalclinic.controller;

import com.kaaper11.medicalclinic.dto.CreateVisitDto;
import com.kaaper11.medicalclinic.dto.VisitDto;
import com.kaaper11.medicalclinic.dto.VisitResponseDto;
import com.kaaper11.medicalclinic.service.VisitService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/visits")
@RequiredArgsConstructor
public class VisitController {
    private final VisitService visitService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    VisitDto createVisit(@RequestBody CreateVisitDto visitDto) {
        return visitService.addVisit(visitDto);
    }

    @PutMapping("/{visitId}/book/{patientId}")
    @ResponseStatus(HttpStatus.OK)
    public VisitResponseDto bookVisit(@PathVariable Long visitId, @PathVariable Long patientId) {
        return visitService.bookVisit(visitId, patientId);
    }

    @GetMapping("/{patientId}")
    public List<VisitResponseDto> getVisit(@PathVariable Long patientId) {
        return visitService.getVisitsByPatientId(patientId);
    }
}
