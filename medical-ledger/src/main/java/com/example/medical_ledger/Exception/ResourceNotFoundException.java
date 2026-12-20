package com.example.medical_ledger.Exception;

public class ResourceNotFoundException extends RuntimeException{

   public ResourceNotFoundException(String message){
        super(message);
    }
}
