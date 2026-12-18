package com.example.medical_ledger.Controller;

import com.example.medical_ledger.DTO.PatientProfileRequestDto;
import com.example.medical_ledger.DTO.PatientProfileResponseDto;
import com.example.medical_ledger.Entity.PatientProfile;
import com.example.medical_ledger.Service.PatientProfileService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/profile")
public class PatientProfileController {

    PatientProfileService patientProfileService;

    public PatientProfileController(PatientProfileService patientProfileService) {
        this.patientProfileService = patientProfileService;
    }

    @PostMapping("/create/{user_id}")
    public void createProfile(@RequestBody PatientProfileRequestDto patientProfileRequestDto, @PathVariable Long user_id){
        patientProfileService.createProfile(patientProfileRequestDto ,user_id);
    }

    @PutMapping("/update/{user_id}")
    public void updateProfile(@RequestBody PatientProfileRequestDto patientProfileRequestDto,@PathVariable Long user_id){
        patientProfileService.updateProfile(patientProfileRequestDto , user_id);
    }

    @GetMapping("/get/{user_id}")
    public PatientProfileResponseDto getProfile(@PathVariable Long user_id){
       return patientProfileService.getProfile(user_id);
    }

    @DeleteMapping("/delete/{user_id}")
    public void deleteProfile(@PathVariable Long user_id){
        patientProfileService.deleteProfile(user_id);
    }

}
