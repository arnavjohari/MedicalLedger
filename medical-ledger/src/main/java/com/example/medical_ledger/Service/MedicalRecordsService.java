package com.example.medical_ledger.Service;

import com.example.medical_ledger.DTO.MedicalRecordsRequestDto;
import com.example.medical_ledger.DTO.MedicalRecordsResponseDto;
import com.example.medical_ledger.Entity.MedicalRecords;
import com.example.medical_ledger.Entity.SharedAccess;
import com.example.medical_ledger.Entity.User;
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
    public void createRecord(MedicalRecordsRequestDto medicalRecordsRequestDto , Long patient_id){
        User user = userRepository.findById(patient_id).orElseThrow(() -> new RuntimeException("No Patient Found"));

        MedicalRecords medicalRecords = medicalRecordsMapper.mapToMedicalRecords(medicalRecordsRequestDto);
        medicalRecords.setUser(user);

        medicalRecordsRepository.save(medicalRecords);
    }

    @Transactional
    public List<MedicalRecordsResponseDto> getRecords(Long patient_id , Long doctor_id){

        SharedAccess sharedAccess = sharedAccessRepository.findByUserPatientIdAndUserDoctorId(patient_id, doctor_id).orElseThrow(() -> new RuntimeException("No Access Found"));

        if(sharedAccess.getStatus() == Status.Active){
            List<MedicalRecords> medicalRecords = medicalRecordsRepository.findByUser_idOrderByCreatedAtDesc(patient_id);

            List<MedicalRecordsResponseDto> dtos = new ArrayList<>();

            for(MedicalRecords record : medicalRecords){
                dtos.add(medicalRecordsMapper.mapToDto(record,patient_id));
            }
            return dtos;
        }
     return null;  // Todo - Later add exception handling
    }

    @Transactional
    public void deleteRecord(Long id){

        medicalRecordsRepository.deleteById(id);
    }
}
