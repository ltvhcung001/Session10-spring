package org.example.session10.controller;

import org.example.session10.dto.request.PrescriptionDto;
import org.example.session10.dto.request.PrescriptionRequestDto;
import org.example.session10.dto.response.ApiResponse;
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
    public ResponseEntity<ApiResponse<PrescriptionDto>> getPrescriptionForPatient(@PathVariable Long patientId, @PathVariable Long prescriptionId) {
        Optional<PrescriptionDto> dto = patientService.getPrescriptionForPatient(patientId, prescriptionId);
        if (dto.isPresent()) {
            ApiResponse<PrescriptionDto> response = ApiResponse.success(dto.get());
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<PrescriptionDto> response = ApiResponse.error(404, "Prescription not found");
            return ResponseEntity.status(404).body(response);
        }
    }

    @PostMapping("/{patientId}/prescriptions")
    public ResponseEntity<ApiResponse<PrescriptionDto>> addPrescriptionForPatient(@PathVariable Long patientId, @RequestBody PrescriptionRequestDto request) {
        Optional<PrescriptionDto> dto = patientService.addPrescriptionForPatient(patientId, request);
        if (dto.isPresent()) {
            ApiResponse<PrescriptionDto> response = ApiResponse.success(dto.get());
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<PrescriptionDto> response = ApiResponse.error(404, "Patient not found");
            return ResponseEntity.status(404).body(response);
        }
    }
}
