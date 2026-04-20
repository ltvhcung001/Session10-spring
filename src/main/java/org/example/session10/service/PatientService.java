package org.example.session10.service;

import org.example.session10.dto.request.PrescriptionDto;
import org.example.session10.dto.request.PrescriptionRequestDto;
import org.example.session10.entities.Patient;
import org.example.session10.entities.Prescription;
import org.example.session10.exception.ResourceNotFoundException;
import org.example.session10.repository.PatientRepository;
import org.example.session10.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PatientService {

    private final PrescriptionRepository prescriptionRepository;
    private final PatientRepository patientRepository;

    public PatientService(PrescriptionRepository prescriptionRepository, PatientRepository patientRepository) {
        this.prescriptionRepository = prescriptionRepository;
        this.patientRepository = patientRepository;
    }

    public PrescriptionDto getPrescriptionForPatient(Long patientId, Long prescriptionId) {
        Prescription prescription = prescriptionRepository.findByIdAndPatientId(prescriptionId, patientId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy đơn thuốc với ID: " + prescriptionId + " của bệnh nhân: " + patientId));
        return convertToDto(prescription);
    }

    public PrescriptionDto addPrescriptionForPatient(Long patientId, PrescriptionRequestDto request) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bệnh nhân với ID: " + patientId));
        Prescription prescription = new Prescription();
        prescription.setMedication(request.getMedication());
        prescription.setDosage(request.getDosage());
        prescription.setPatient(patient);
        Prescription saved = prescriptionRepository.save(prescription);
        return convertToDto(saved);
    }

    private PrescriptionDto convertToDto(Prescription prescription) {
        PrescriptionDto dto = new PrescriptionDto();
        dto.setId(prescription.getId());
        dto.setPatientId(prescription.getPatient().getId());
        dto.setPatientName(prescription.getPatient().getFullName());
        dto.setMedication(prescription.getMedication());
        dto.setDosage(prescription.getDosage());
        return dto;
    }
}
