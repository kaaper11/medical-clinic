package com.kaaper11.medicalclinic.controller;

import com.kaaper11.medicalclinic.dto.ClinicDto;
import com.kaaper11.medicalclinic.dto.ErrorMessageDto;
import com.kaaper11.medicalclinic.service.ClinicService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clinics")
@RequiredArgsConstructor
public class ClinicController {

    private final ClinicService clinicService;

    @Operation(summary = "Get all clinics from repository")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Clinics successfully retrieved"),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @GetMapping
    List<ClinicDto> getAllClinics(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "2") int size) {
        return clinicService.getAllClinics(page, size);
    }

    @Operation(summary = "Get clinic from repository by its id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Clinic successfully found"),
            @ApiResponse(responseCode = "404", description = "Clinic with the specified id was not found",
                    content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @GetMapping("/{id}")
    ClinicDto getClinicById(@PathVariable Long id) {
        return clinicService.getClinicById(id);
    }

    @Operation(summary = "Create clinic in repository and return it")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Clinic successfully created"),
            @ApiResponse(responseCode = "400", description = "Invalid clinic data provided", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ClinicDto createClinic(@RequestBody ClinicDto clinicDto) {
        return clinicService.createClinic(clinicDto);
    }

    @Operation(summary = "Delete clinic from repository")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Clinic successfully deleted"),
            @ApiResponse(responseCode = "404", description = "Clinic with the specified id was not found",
                    content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteClinicById(@PathVariable Long id) {
        clinicService.deleteClinicById(id);
    }
}