package org.example.session10.service;

import org.example.session10.dto.request.AppointmentDto;
import org.example.session10.dto.request.DoctorUpdateRequestDto;
import org.example.session10.dto.response.DoctorDto;
import org.example.session10.entities.Appointment;
import org.example.session10.entities.Doctor;
import org.example.session10.exception.ResourceNotFoundException;
import org.example.session10.repository.AppointmentRepository;
import org.example.session10.repository.DoctorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;

    public DoctorService(AppointmentRepository appointmentRepository, DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
    }

    public List<AppointmentDto> getAppointmentsForDoctor(Long doctorId) {
        List<Appointment> appointments = appointmentRepository.findByDoctorId(doctorId);
        return appointments.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public Page<DoctorDto> getDoctors(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Doctor> doctorPage = doctorRepository.findAll(pageable);
        return doctorPage.map(this::convertToDoctorDto);
    }

    public DoctorDto updateDoctor(Long doctorId, DoctorUpdateRequestDto request) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bác sĩ với ID: " + doctorId));

        String fullName = buildFullName(request.getFirstName(), request.getLastName());
        if (!fullName.isBlank()) {
            doctor.setFullName(fullName);
        }
        if (request.getEmail() != null) {
            doctor.setEmail(request.getEmail());
        }
        if (request.getDob() != null) {
            doctor.setDob(request.getDob());
        }
        if (request.getPhone() != null) {
            doctor.setPhone(request.getPhone());
        }
        if (request.getYearsOfExperience() != null) {
            doctor.setYearsOfExperience(request.getYearsOfExperience());
        }

        Doctor updatedDoctor = doctorRepository.save(doctor);
        return convertToDoctorDto(updatedDoctor);
    }

    private AppointmentDto convertToDto(Appointment appointment) {
        AppointmentDto dto = new AppointmentDto();
        dto.setId(appointment.getId());
        dto.setDoctorId(appointment.getDoctor().getId());
        dto.setDoctorName(appointment.getDoctor().getFullName());
        dto.setPatientId(appointment.getPatient().getId());
        dto.setPatientName(appointment.getPatient().getFullName());
        dto.setAppointmentTime(appointment.getAppointmentTime());
        dto.setReason(appointment.getReason());
        dto.setCreatedAt(appointment.getCreatedAt());
        return dto;
    }

    private DoctorDto convertToDoctorDto(Doctor doctor) {
        DoctorDto dto = new DoctorDto();
        dto.setId(doctor.getId());
        dto.setFullName(doctor.getFullName());
        dto.setEmail(doctor.getEmail());
        dto.setDob(doctor.getDob());
        dto.setPhone(doctor.getPhone());
        dto.setYearsOfExperience(doctor.getYearsOfExperience());
        return dto;
    }

    private String buildFullName(String firstName, String lastName) {
        String safeFirstName = firstName == null ? "" : firstName.trim();
        String safeLastName = lastName == null ? "" : lastName.trim();
        return (safeFirstName + " " + safeLastName).trim();
    }
}
