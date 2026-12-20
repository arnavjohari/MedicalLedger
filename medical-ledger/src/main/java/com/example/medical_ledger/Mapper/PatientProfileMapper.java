package com.example.medical_ledger.Mapper;

import com.example.medical_ledger.DTO.PatientProfileRequestDto;
import com.example.medical_ledger.DTO.PatientProfileResponseDto;
import com.example.medical_ledger.Entity.PatientProfile;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class PatientProfileMapper {
    public PatientProfile mapToPatientProfile(PatientProfileRequestDto patientProfileRequestDto){
        PatientProfile patientProfile = new PatientProfile();

        patientProfile.setEmergencyContactRelation(patientProfileRequestDto.getEmergencyContactRelation());
        patientProfile.setAllergy(patientProfileRequestDto.getAllergy());
        patientProfile.setEmergencyContactAge(patientProfileRequestDto.getEmergencyContactAge());
        patientProfile.setChronicDiseases(patientProfileRequestDto.getChronicDiseases());
        patientProfile.setEmergencyContactName(patientProfileRequestDto.getEmergencyContactName());
        patientProfile.setEmergencyContactPhone(patientProfileRequestDto.getEmergencyContactPhone());
        patientProfile.setSurgicalHistory(patientProfileRequestDto.getSurgicalHistory());


        return patientProfile;
    }

    public PatientProfileResponseDto mapToDto(PatientProfile patientProfile , Long user_Id){

        PatientProfileResponseDto patientProfileResponseDto = new PatientProfileResponseDto();
        patientProfileResponseDto.setEmergencyContactRelation(patientProfile.getEmergencyContactRelation());
        patientProfileResponseDto.setAllergy(patientProfile.getAllergy());
        patientProfileResponseDto.setEmergencyContactAge(patientProfile.getEmergencyContactAge());
        patientProfileResponseDto.setChronicDiseases(patientProfile.getChronicDiseases());
        patientProfileResponseDto.setEmergencyContactName(patientProfile.getEmergencyContactName());
        patientProfileResponseDto.setEmergencyContactPhone(patientProfile.getEmergencyContactPhone());
        patientProfileResponseDto.setSurgicalHistory(patientProfile.getSurgicalHistory());
        patientProfileResponseDto.setId(patientProfile.getId());
        patientProfileResponseDto.setUserId(user_Id);

        return patientProfileResponseDto;
    }
}
