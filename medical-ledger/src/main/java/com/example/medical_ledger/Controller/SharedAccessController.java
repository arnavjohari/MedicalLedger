package com.example.medical_ledger.Controller;

import com.example.medical_ledger.Entity.SharedAccess;
import com.example.medical_ledger.Service.SharedAccessService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shared_access")
public class SharedAccessController {

    SharedAccessService sharedAccessService;

    public SharedAccessController(SharedAccessService sharedAccessService) {
        this.sharedAccessService = sharedAccessService;
    }
    @PostMapping("/{patient_id}/{doctor_id}")
    public ResponseEntity<SharedAccess> createAccess(@RequestBody SharedAccess sharedAccess , @PathVariable Long patient_id , @PathVariable Long doctor_id){
        sharedAccessService.createAccess(sharedAccess , patient_id , doctor_id);
        return ResponseEntity.status(HttpStatus.CREATED).body(sharedAccess);
    }

    // Todo - we dont need get here now we will use this table for a check before get in other tables
    @DeleteMapping("/{id}")
    public  ResponseEntity<String> revokeAccess(@PathVariable Long id){

        sharedAccessService.revokeAccess(id);
        return ResponseEntity.ok("Access Revoked");
    }
    @DeleteMapping
    public ResponseEntity<Void> deleteAccess(){

        sharedAccessService.deleteAccess();
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
