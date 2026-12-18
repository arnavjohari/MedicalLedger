package com.example.medical_ledger.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PatientProfileResponseDto {

    private Long Id;
    private Long userId;
    private String chronicDiseases;
    private String surgicalHistory;
    private String allergy;
    private String emergencyContactName;
    private String emergencyContactRelation;
    private Integer emergencyContactAge;
    private String emergencyContactPhone;
}
