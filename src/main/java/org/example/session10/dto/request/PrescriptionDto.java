package org.example.session10.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PrescriptionDto {
    private Long id;
    private Long patientId;
    private String patientName;
    private String medication;
    private String dosage;
}
