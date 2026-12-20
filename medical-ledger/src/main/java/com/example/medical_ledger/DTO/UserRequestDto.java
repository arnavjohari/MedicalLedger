package com.example.medical_ledger.DTO;

import com.example.medical_ledger.eNums.Gender;
import com.example.medical_ledger.eNums.Role;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDto {

    private String email;
    private String name;
    private String password;
    private  Integer age;
    private String phoneNo;
    private Role role;
    private Gender gender;
}
