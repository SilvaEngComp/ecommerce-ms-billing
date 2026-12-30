package com.eliabsilva.ecommerce.billing.web.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.eliabsilva.ecommerce.billing.application.ports.input.ProcessBillingUseCase;

import java.net.URI;
import java.net.URISyntaxException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
public class BillingController {

    private final ProcessBillingUseCase service;

    public BillingController(ProcessBillingUseCase processBillingUseCase){
        this.service = processBillingUseCase;
    }

    @PostMapping("/generate")
    public ResponseEntity<String> postMethodName(@RequestParam("file") MultipartFile file) {
        try{

         this.service.uploadFileToS3(file);

         return ResponseEntity.ok("File was success sent");
        }catch(Exception e){
            return ResponseEntity.status(500).body("Error while sending file "+e.getMessage());
        }
        
    }

    @GetMapping("/retrieve/{fileName}")
    public ResponseEntity<String> retrieveBilling(@PathVariable("fileName") String fileName) {
        try{
        return ResponseEntity.ok(this.service.getUrl(fileName).toString());
        }catch(URISyntaxException e){
            return ResponseEntity.status(500).body("Error while retrieving file "+e.getMessage());
        }
    }
    
    


}
