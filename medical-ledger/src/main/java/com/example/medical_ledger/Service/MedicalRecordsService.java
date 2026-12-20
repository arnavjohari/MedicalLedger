package com.example.medical_ledger.Service;

import com.example.medical_ledger.DTO.MedicalRecordsRequestDto;
import com.example.medical_ledger.DTO.MedicalRecordsResponseDto;
import com.example.medical_ledger.Entity.MedicalRecords;
import com.example.medical_ledger.Entity.SharedAccess;
import com.example.medical_ledger.Entity.User;
import com.example.medical_ledger.Exception.ResourceNotFoundException;
import com.example.medical_ledger.Mapper.MedicalRecordsMapper;
import com.example.medical_ledger.Repository.MedicalRecordsRepository;
import com.example.medical_ledger.Repository.SharedAccessRepository;
import com.example.medical_ledger.Repository.UserRepository;
import com.example.medical_ledger.eNums.Status;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MedicalRecordsService {

    MedicalRecordsRepository medicalRecordsRepository;
    UserRepository userRepository;
    SharedAccessRepository sharedAccessRepository;
    MedicalRecordsMapper medicalRecordsMapper;

    public MedicalRecordsService(MedicalRecordsRepository medicalRecordsRepository , UserRepository userRepository ,
                                   SharedAccessRepository sharedAccessRepository ,
                                      MedicalRecordsMapper medicalRecordsMapper) {
        this.medicalRecordsRepository = medicalRecordsRepository;
        this.userRepository = userRepository;
        this.sharedAccessRepository = sharedAccessRepository;
        this.medicalRecordsMapper = medicalRecordsMapper;
    }

    @Transactional
    public MedicalRecordsResponseDto createRecord(MedicalRecordsRequestDto medicalRecordsRequestDto , Long patient_id){
        User user = userRepository.findById(patient_id).orElseThrow(() -> new ResourceNotFoundException("No Patient Found"));

        MedicalRecords medicalRecords = medicalRecordsMapper.mapToMedicalRecords(medicalRecordsRequestDto);
        medicalRecords.setUser(user);
        medicalRecordsRepository.save(medicalRecords);

        return medicalRecordsMapper.mapToDto(medicalRecords , patient_id);
    }

    @Transactional
    public List<MedicalRecordsResponseDto> getRecords(Long patient_id , Long doctor_id){

        SharedAccess sharedAccess = sharedAccessRepository.findByUserPatientIdAndUserDoctorId(patient_id, doctor_id).
                orElseThrow(() -> new ResourceNotFoundException("No Access Request Found"));

        if(sharedAccess.getStatus() != Status.Active){
            throw new ResourceNotFoundException("Doctor Has Not accepted the Request");
        }
            List<MedicalRecords> medicalRecords = medicalRecordsRepository.findByUser_idOrderByCreatedAtDesc(patient_id);
            List<MedicalRecordsResponseDto> dtos = new ArrayList<>();

            for(MedicalRecords record : medicalRecords){
                dtos.add(medicalRecordsMapper.mapToDto(record,patient_id));
            }
            return dtos;

    }

    @Transactional
    public void deleteRecord(Long id){

        medicalRecordsRepository.deleteById(id);
    }
}
