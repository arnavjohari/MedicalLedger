package com.example.medical_ledger.Mapper;

import com.example.medical_ledger.DTO.MedicalRecordsRequestDto;
import com.example.medical_ledger.DTO.MedicalRecordsResponseDto;
import com.example.medical_ledger.Entity.MedicalRecords;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class MedicalRecordsMapper {
    public MedicalRecords mapToMedicalRecords(MedicalRecordsRequestDto medicalRecordsRequestDto){
        MedicalRecords medicalRecords = new MedicalRecords();

        medicalRecords.setDiagnosis(medicalRecordsRequestDto.getDiagnosis());
        medicalRecords.setPrescription(medicalRecordsRequestDto.getPrescription());


        return medicalRecords;
    }

    public MedicalRecordsResponseDto mapToDto(MedicalRecords medicalRecords , Long patient_Id){

        MedicalRecordsResponseDto medicalRecordsResponseDto = new MedicalRecordsResponseDto();

        medicalRecordsResponseDto.setDiagnosis(medicalRecords.getDiagnosis());
        medicalRecordsResponseDto.setPrescription(medicalRecords.getPrescription());
        medicalRecordsResponseDto.setId(medicalRecords.getId());
        medicalRecordsResponseDto.setCreatedAt(medicalRecords.getCreatedAt());
        medicalRecordsResponseDto.setPatientId(patient_Id);

        return medicalRecordsResponseDto;

    }
}
