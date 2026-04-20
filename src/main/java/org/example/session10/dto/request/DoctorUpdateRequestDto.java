package org.example.session10.dto.request;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DoctorUpdateRequestDto {
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate dob;
    private String phone;
    private Integer yearsOfExperience;
}