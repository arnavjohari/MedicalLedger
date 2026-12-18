package com.example.medical_ledger.DTO;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class MedicalRecordsResponseDto {

    private Long id;
    private Long patientId;
    private String diagnosis;
    private String prescription;
    private LocalDateTime createdAt;
}
