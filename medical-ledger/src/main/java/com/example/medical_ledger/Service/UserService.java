package com.example.medical_ledger.Service;

import com.example.medical_ledger.DTO.UserRequestDto;
import com.example.medical_ledger.DTO.UserResponseDto;
import com.example.medical_ledger.Entity.User;
import com.example.medical_ledger.Exception.ResourceNotFoundException;
import com.example.medical_ledger.Mapper.UserMapper;
import com.example.medical_ledger.Repository.MedicalRecordsRepository;
import com.example.medical_ledger.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private UserRepository userRepository;
    private MedicalRecordsRepository medicalRecordsRepository;
    private UserMapper userMapper;

    public UserService(UserRepository userRepository , MedicalRecordsRepository medicalRecordsRepository , UserMapper userMapper) {

        this.medicalRecordsRepository = medicalRecordsRepository;
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Transactional
    public UserResponseDto createUser(UserRequestDto userRequestDto){
        User user = userMapper.mapToUser(userRequestDto);
        userRepository.save(user);

        return userMapper.mapToDto(user);
    }

    @Transactional
    public UserResponseDto getUser(Long id){

        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No User Found"));

        return userMapper.mapToDto(user);
    }

    @Transactional
    public UserResponseDto updateUser(UserRequestDto userRequestDto , Long id){

        User UserToChange = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No User Found"));


        //Todo - add edge case and add checks so only the changed value is set not all

        if(userRequestDto.getAge() != null) {
            UserToChange.setAge(userRequestDto.getAge());
        }

        if(userRequestDto.getName() != null) {
            UserToChange.setName(userRequestDto.getName());
        }

        if(userRequestDto.getEmail() != null) {
            UserToChange.setEmail(userRequestDto.getEmail());
        }

        if(userRequestDto.getGender() != null) {
            UserToChange.setGender(userRequestDto.getGender());
        }

        if(userRequestDto.getPassword() != null) {
            UserToChange.setPassword(userRequestDto.getPassword());
        }

        if(userRequestDto.getPhoneNo() != null) {
            UserToChange.setPhoneNo(userRequestDto.getPhoneNo());
        }

        if(userRequestDto.getRole() != null) {
            UserToChange.setRole(userRequestDto.getRole());
        }

        userRepository.save(UserToChange);

        return userMapper.mapToDto(UserToChange);
    }

    @Transactional
    public ResponseEntity<String> deleteUser(Long id){
        User existingUser = userRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        userRepository.deleteById(id);

        return ResponseEntity.ok("User Deleted");
    }
}
