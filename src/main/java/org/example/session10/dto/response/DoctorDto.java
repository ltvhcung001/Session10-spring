package org.example.session10.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DoctorDto {
    private Long id;
    private String fullName;
    private String email;
    private LocalDate dob;
    private String phone;
    private int yearsOfExperience;
}
