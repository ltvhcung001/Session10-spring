package org.example.session10.service;

import org.example.session10.dto.request.PrescriptionDto;
import org.example.session10.dto.request.PrescriptionRequestDto;
import org.example.session10.entities.Patient;
import org.example.session10.entities.Prescription;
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

    public Optional<PrescriptionDto> getPrescriptionForPatient(Long patientId, Long prescriptionId) {
        Optional<Prescription> prescription = prescriptionRepository.findByIdAndPatientId(prescriptionId, patientId);
        return prescription.map(this::convertToDto);
    }

    public Optional<PrescriptionDto> addPrescriptionForPatient(Long patientId, PrescriptionRequestDto request) {
        Optional<Patient> patientOpt = patientRepository.findById(patientId);
        if (patientOpt.isEmpty()) {
            return Optional.empty();
        }
        Prescription prescription = new Prescription();
        prescription.setMedication(request.getMedication());
        prescription.setDosage(request.getDosage());
        prescription.setPatient(patientOpt.get());
        Prescription saved = prescriptionRepository.save(prescription);
        return Optional.of(convertToDto(saved));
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
