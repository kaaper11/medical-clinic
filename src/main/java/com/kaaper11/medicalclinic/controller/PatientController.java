package com.kaaper11.medicalclinic.controller;

import com.kaaper11.medicalclinic.dto.PasswordRequest;
import com.kaaper11.medicalclinic.dto.PatientDto;
import com.kaaper11.medicalclinic.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @GetMapping
    List<PatientDto> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{email}")
    PatientDto getPatientByEmail(@PathVariable String email) {
        return patientService.getPatientByEmail(email);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    PatientDto addPatient(@RequestBody PatientDto patient) {
        return patientService.addPatient(patient);
    }

    @DeleteMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deletePatient(@PathVariable String email) {
        patientService.deletePatient(email);
    }

    @PutMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updatePatient(@PathVariable String email, @RequestBody PatientDto patient) {
        patientService.updatePatient(email, patient);
    }

    @PatchMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updatePassword(@PathVariable String email, @RequestBody PasswordRequest passwordRequest) {
        patientService.updatePassword(email, passwordRequest.password());
    }
}
