package com.eliabsilva.ecommerce.billing.web.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.eliabsilva.ecommerce.billing.application.ports.input.ProcessBillingUseCase;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;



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
    public String retrieveBilling(@RequestAttribute("fileName") String fileName) {
        return this.service.getUrl(fileName);
    }
    
    


}
