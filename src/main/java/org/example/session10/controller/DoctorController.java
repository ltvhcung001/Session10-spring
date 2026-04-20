package org.example.session10.controller;

import org.example.session10.dto.request.AppointmentDto;
import org.example.session10.dto.request.DoctorUpdateRequestDto;
import org.example.session10.dto.response.ApiResponse;
import org.example.session10.dto.response.DoctorDto;
import org.example.session10.dto.response.Meta;
import org.example.session10.service.DoctorService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping("/{doctorId}/appointments")
    public ResponseEntity<ApiResponse<List<AppointmentDto>>> getAppointmentsForDoctor(@PathVariable Long doctorId) {
        List<AppointmentDto> dtos = doctorService.getAppointmentsForDoctor(doctorId);
        ApiResponse<List<AppointmentDto>> response = ApiResponse.success(dtos);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DoctorDto>>> getDoctors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<DoctorDto> doctorPage = doctorService.getDoctors(page, size);
        List<DoctorDto> doctors = doctorPage.getContent();
        Meta meta = new Meta(
                doctorPage.getTotalElements(),
                doctorPage.getNumber(),
                doctorPage.getTotalPages(),
                doctorPage.getSize());
        ApiResponse<List<DoctorDto>> response = ApiResponse.success(doctors, meta);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{doctorId}")
    public ResponseEntity<ApiResponse<DoctorDto>> updateDoctor(
            @PathVariable Long doctorId,
            @RequestBody DoctorUpdateRequestDto request) {
        DoctorDto dto = doctorService.updateDoctor(doctorId, request);
        ApiResponse<DoctorDto> response = ApiResponse.success(dto);
        return ResponseEntity.ok(response);
    }
}
