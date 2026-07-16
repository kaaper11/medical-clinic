package com.kaaper11.medicalclinic.controller;

import com.kaaper11.medicalclinic.model.Patient;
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
    List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{email}")
    Patient getPatientByEmail(@PathVariable String email) {
        return patientService.getPatientByEmail(email);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    Patient addPatient(@RequestBody Patient patient) {
        return patientService.addPatient(patient);
    }

    @DeleteMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deletePatient(@PathVariable String email) {
        patientService.deletePatient(email);
    }

    @PutMapping
    Patient updatePatient(@RequestBody Patient patient) {
        return patientService.updatePatient(patient);
    }

    @PatchMapping("/{email}")
    Patient updatePassword(@PathVariable String email, @RequestBody String password) {
        return patientService.updatePassword(email, password);
    }
}
