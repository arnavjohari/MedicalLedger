package com.example.medical_ledger.Service;

import com.example.medical_ledger.DTO.PatientProfileRequestDto;
import com.example.medical_ledger.DTO.PatientProfileResponseDto;
import com.example.medical_ledger.Entity.PatientProfile;
import com.example.medical_ledger.Entity.User;
import com.example.medical_ledger.Exception.ResourceNotFoundException;
import com.example.medical_ledger.Mapper.PatientProfileMapper;
import com.example.medical_ledger.Repository.PatientProfileRepository;
import com.example.medical_ledger.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PatientProfileService {

    PatientProfileRepository patientProfileRepository;
    UserRepository userRepository;
    PatientProfileMapper patientProfileMapper;

    public PatientProfileService(PatientProfileRepository patientProfileRepository , UserRepository userRepository ,
                                  PatientProfileMapper patientProfileMapper) {
        this.patientProfileRepository = patientProfileRepository;
        this.userRepository = userRepository;
        this.patientProfileMapper = patientProfileMapper;
    }

    @Transactional
    public PatientProfileResponseDto createProfile(PatientProfileRequestDto patientProfileRequestDto , Long user_id){
        User user = userRepository.findById(user_id).orElseThrow(()->new ResourceNotFoundException("No User Found"));

        PatientProfile patientProfile = patientProfileMapper.mapToPatientProfile(patientProfileRequestDto);
        patientProfile.setUser(user);
        patientProfileRepository.save(patientProfile);

        return patientProfileMapper.mapToDto(patientProfile , user_id);
    }

    @Transactional
    public PatientProfileResponseDto updateProfile(PatientProfileRequestDto patientProfileRequestDto , Long user_id){
        PatientProfile currProfile = patientProfileRepository.findByUser_id(user_id).
                orElseThrow(() -> new ResourceNotFoundException("No Such Profile Found"));


        if(patientProfileRequestDto.getAllergy() != null){
            currProfile.setAllergy(patientProfileRequestDto.getAllergy());
        }

        if(patientProfileRequestDto.getChronicDiseases() != null){
            currProfile.setChronicDiseases(patientProfileRequestDto.getChronicDiseases());
        }

        if(patientProfileRequestDto.getEmergencyContactAge() != null){
            currProfile.setEmergencyContactAge(patientProfileRequestDto.getEmergencyContactAge());
        }

        if(patientProfileRequestDto.getEmergencyContactName() != null){
            currProfile.setEmergencyContactName(patientProfileRequestDto.getEmergencyContactName());
        }

        if(patientProfileRequestDto.getEmergencyContactRelation() != null){
            currProfile.setEmergencyContactRelation(patientProfileRequestDto.getEmergencyContactRelation());
        }

        if(patientProfileRequestDto.getEmergencyContactPhone() != null){
            currProfile.setEmergencyContactPhone(patientProfileRequestDto.getEmergencyContactPhone());
        }

        if(patientProfileRequestDto.getSurgicalHistory() != null){
            currProfile.setSurgicalHistory(patientProfileRequestDto.getSurgicalHistory());
        }

        patientProfileRepository.save(currProfile);

        return patientProfileMapper.mapToDto(currProfile,user_id);
    }

    @Transactional
    public PatientProfileResponseDto getProfile(Long user_id){
       PatientProfile patientProfile = patientProfileRepository.findByUser_id(user_id).
               orElseThrow(() -> new ResourceNotFoundException("No Such Profile Found"));

       return patientProfileMapper.mapToDto(patientProfile , user_id);
    }

    @Transactional
    public void deleteProfile(Long user_id){
        User user = userRepository.findById(user_id).orElseThrow(()->new ResourceNotFoundException("No User Found"));

        patientProfileRepository.deleteByUser_id(user_id);
    }
}
