package org.example.session10.controller;

import dto.PrescriptionDto;
import dto.PrescriptionRequestDto;
import org.example.session10.service.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/{patientId}/prescriptions/{prescriptionId}")
    public ResponseEntity<PrescriptionDto> getPrescriptionForPatient(@PathVariable Long patientId, @PathVariable Long prescriptionId) {
        Optional<PrescriptionDto> dto = patientService.getPrescriptionForPatient(patientId, prescriptionId);
        return dto.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{patientId}/prescriptions")
    public ResponseEntity<PrescriptionDto> addPrescriptionForPatient(@PathVariable Long patientId, @RequestBody PrescriptionRequestDto request) {
        Optional<PrescriptionDto> dto = patientService.addPrescriptionForPatient(patientId, request);
        return dto.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
