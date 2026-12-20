package com.example.medical_ledger.DTO;

import com.example.medical_ledger.eNums.Gender;
import com.example.medical_ledger.eNums.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDto {

    private Long id;
    private String email;
    private String name;
    private String password;
    private  Integer age;
    private String phoneNo;
    private Role role;
    private Gender gender;
}
