package com.kaaper11.medicalclinic.controller;

import com.kaaper11.medicalclinic.dto.DoctorDto;
import com.kaaper11.medicalclinic.dto.ErrorMessageDto;
import com.kaaper11.medicalclinic.dto.PageDto;
import com.kaaper11.medicalclinic.service.DoctorService;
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
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @Operation(summary = "Get all doctors from repository")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Doctors successfully retrieved"),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @GetMapping
    PageDto<DoctorDto> getAllDoctors(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "2") int size) {
        return doctorService.getAllDoctors(page, size);
    }

    @Operation(summary = "Get doctor from repository by its email")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Doctor successfully found"),
            @ApiResponse(responseCode = "404", description = "Doctor with the specified email was not found",
                    content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @GetMapping("/{email}")
    DoctorDto getDoctorByEmail(@PathVariable String email) {
        return doctorService.getDoctorByEmail(email);
    }

    @Operation(summary = "Create doctor in repository and return it")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Doctor successfully created"),
            @ApiResponse(responseCode = "400", description = "Invalid doctor data provided", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    DoctorDto addDoctor(@RequestBody DoctorDto doctorDto) {
        return doctorService.addDoctor(doctorDto);
    }

    @Operation(summary = "Delete doctor from repository")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Doctor successfully deleted"),
            @ApiResponse(responseCode = "404", description = "Doctor with the specified email was not found",
                    content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @DeleteMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteDoctor(@PathVariable String email) {
        doctorService.deleteDoctor(email);
    }

    @Operation(summary = "Update all information for the doctor with the specified email address.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Doctor successfully updated"),
            @ApiResponse(responseCode = "400", description = "Invalid doctor data provided", content = @Content),
            @ApiResponse(responseCode = "404", description = "Doctor with the specified email was not found",
                    content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @PutMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updateDoctor(@PathVariable String email, @RequestBody DoctorDto doctorDto) {
        doctorService.updateDoctor(email, doctorDto);
    }


    @Operation(summary = "Assign clinic to doctor")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Clinic successfully assigned to doctor"),
            @ApiResponse(responseCode = "404", description = "Doctor or clinic with the specified identifier was not found",
                    content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @PostMapping("/{email}/clinics/{clinicId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void assignClinicToDoctor(@PathVariable String email,
                              @PathVariable Long clinicId) {
        doctorService.assignClinicToDoctor(email, clinicId);
    }
}