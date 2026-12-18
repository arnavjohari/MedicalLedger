package com.example.medical_ledger.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicalRecordsRequestDto {
    private String diagnosis;
    private String prescription;
}
