package com.example.medical_ledger.Controller;

import com.example.medical_ledger.DTO.MedicalRecordsRequestDto;
import com.example.medical_ledger.DTO.MedicalRecordsResponseDto;
import com.example.medical_ledger.Entity.MedicalRecords;
import com.example.medical_ledger.Service.MedicalRecordsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical_records")
public class MedicalRecordsController {

    private MedicalRecordsService medicalRecordsService;

    public MedicalRecordsController(MedicalRecordsService medicalRecordsService) {
        this.medicalRecordsService = medicalRecordsService;
    }

    @PostMapping("/{patient_id}")
    public ResponseEntity<MedicalRecordsResponseDto> createRecord(@RequestBody MedicalRecordsRequestDto medicalRecordsRequestDto , @PathVariable Long patient_id) {
       MedicalRecordsResponseDto medicalRecordsResponseDto = medicalRecordsService.createRecord(medicalRecordsRequestDto, patient_id);

        return ResponseEntity.status(HttpStatus.CREATED).body(medicalRecordsResponseDto);
    }

    @GetMapping("/{patient_id}/{doctor_id}")
    public ResponseEntity<List<MedicalRecordsResponseDto>> getRecords(@PathVariable Long patient_id , @PathVariable Long doctor_id){
         List<MedicalRecordsResponseDto> medicalRecords= medicalRecordsService.getRecords(patient_id , doctor_id);

        return ResponseEntity.ok(medicalRecords);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>  deleteRecord(@PathVariable Long id) {  // Todo - add edge cases

        medicalRecordsService.deleteRecord(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    }

