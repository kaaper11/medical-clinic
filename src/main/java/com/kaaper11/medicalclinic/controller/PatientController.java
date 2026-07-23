package com.kaaper11.medicalclinic.controller;

import com.kaaper11.medicalclinic.dto.ErrorMessageDto;
import com.kaaper11.medicalclinic.dto.PasswordRequest;
import com.kaaper11.medicalclinic.dto.PatientDto;
import com.kaaper11.medicalclinic.service.PatientService;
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
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @Operation(summary = "Get all patients from repository")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Patients successfully retrieved"),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @GetMapping
    List<PatientDto> getAllPatients() {
        return patientService.getAllPatients();
    }

    @Operation(summary = "Get patient from repository by its email")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Patient successfully found"),
            @ApiResponse(responseCode = "404", description = "Patient with the specified email was not found",
                    content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @GetMapping("/{email}")
    PatientDto getPatientByEmail(@PathVariable String email) {
        return patientService.getPatientByEmail(email);
    }

    @Operation(summary = "Create patient in repository and return it")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Patient successfully created"),
            @ApiResponse(responseCode = "400", description = "Invalid patient data provided", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    PatientDto addPatient(@RequestBody PatientDto patient) {
        return patientService.addPatient(patient);
    }

    @Operation(summary = "Delete patient from repository")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Patient successfully deleted"),
            @ApiResponse(responseCode = "404", description = "Patient with the specified email was not found",
                    content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @DeleteMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deletePatient(@PathVariable String email) {
        patientService.deletePatient(email);
    }

    @Operation(summary = "Update all information for the patient with the specified email address.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Patient successfully updated"),
            @ApiResponse(responseCode = "400", description = "Invalid patient data provided", content = @Content),
            @ApiResponse(responseCode = "404", description = "Patient with the specified email was not found",
                    content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @PutMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updatePatient(@PathVariable String email, @RequestBody PatientDto patient) {
        patientService.updatePatient(email, patient);
    }

    @Operation(summary = "Update password for the patient with the specified email address.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Password successfully updated"),
            @ApiResponse(responseCode = "404", description = "Patient with the specified email was not found",
                    content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @PatchMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updatePassword(@PathVariable String email, @RequestBody PasswordRequest passwordRequest) {
        patientService.updatePassword(email, passwordRequest.password());
    }
}
