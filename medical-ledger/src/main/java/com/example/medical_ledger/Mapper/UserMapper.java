package com.example.medical_ledger.Mapper;

import com.example.medical_ledger.DTO.UserRequestDto;
import com.example.medical_ledger.DTO.UserResponseDto;
import com.example.medical_ledger.Entity.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UserMapper {

    public User mapToUser(UserRequestDto userRequestDto){
        User user = new User();

        user.setPhoneNo(userRequestDto.getPhoneNo());
        user.setName(userRequestDto.getName());
        user.setRole(userRequestDto.getRole());
        user.setGender(userRequestDto.getGender());
        user.setEmail(userRequestDto.getEmail());
        user.setPassword(userRequestDto.getPassword());
        user.setAge(userRequestDto.getAge());


        return user;
    }

    public UserResponseDto mapToDto(User user){

        UserResponseDto userResponseDto = new UserResponseDto();

        userResponseDto.setPhoneNo(user.getPhoneNo());
        userResponseDto.setName(user.getName());
        userResponseDto.setRole(user.getRole());
        userResponseDto.setGender(user.getGender());
        userResponseDto.setEmail(user.getEmail());
        userResponseDto.setPassword(user.getPassword());
        userResponseDto.setAge(user.getAge());
        userResponseDto.setId(user.getId());

        return userResponseDto;
    }
}
