package com.example.medical_ledger.Controller;

import com.example.medical_ledger.DTO.PatientProfileRequestDto;
import com.example.medical_ledger.DTO.PatientProfileResponseDto;
import com.example.medical_ledger.Entity.PatientProfile;
import com.example.medical_ledger.Service.PatientProfileService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/profile")
public class PatientProfileController {

    PatientProfileService patientProfileService;

    public PatientProfileController(PatientProfileService patientProfileService) {
        this.patientProfileService = patientProfileService;
    }

    @PostMapping("/{user_id}")
    public ResponseEntity<PatientProfileResponseDto> createProfile(@RequestBody PatientProfileRequestDto patientProfileRequestDto, @PathVariable Long user_id){
        PatientProfileResponseDto patientProfileResponseDto = patientProfileService.createProfile(patientProfileRequestDto ,user_id);
        return ResponseEntity.status(HttpStatus.CREATED).body(patientProfileResponseDto);
    }

    @PutMapping("/{user_id}")
    public ResponseEntity<PatientProfileResponseDto> updateProfile(@RequestBody PatientProfileRequestDto patientProfileRequestDto,@PathVariable Long user_id){
        PatientProfileResponseDto patientProfileResponseDto = patientProfileService.createProfile(patientProfileRequestDto ,user_id);
        return ResponseEntity.status(HttpStatus.CREATED).body(patientProfileResponseDto);
    }

    @GetMapping("/{user_id}")
    public ResponseEntity<PatientProfileResponseDto> getProfile(@PathVariable Long user_id){
        PatientProfileResponseDto patientProfileResponseDto =patientProfileService.getProfile(user_id);

        return ResponseEntity.ok(patientProfileResponseDto);
    }

    @DeleteMapping("/{user_id}")
    public ResponseEntity<Void> deleteProfile(@PathVariable Long user_id){
        patientProfileService.deleteProfile(user_id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
