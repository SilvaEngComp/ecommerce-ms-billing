package com.eliabsilva.ecommerce.billing.web.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.eliabsilva.ecommerce.billing.application.ports.input.BucketOrchestratorUseCase;
import com.eliabsilva.ecommerce.billing.domain.model.BucketFile;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URISyntaxException;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class BillingController {

    private final BucketOrchestratorUseCase service;

    public BillingController(BucketOrchestratorUseCase processBillingUseCase) {
        this.service = processBillingUseCase;
    }

    @PostMapping("/generate")
    public ResponseEntity<String> postMethodName(@RequestParam("file") MultipartFile file) {
        try (InputStream inputFile = file.getInputStream()) {
            MediaType mediaType = MediaType.parseMediaType(file.getContentType());
            var bucketFile = new BucketFile(file.getOriginalFilename(), inputFile, mediaType, file.getSize());
            this.service.uploadFileToS3(bucketFile);
            this.service.uploadFileToS3(bucketFile);

            return ResponseEntity.ok("File was success sent");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error while sending file " + e.getMessage());
        }

    }

    @GetMapping("/retrieve/{fileName}")
    public ResponseEntity<String> retrieveBilling(@PathVariable("fileName") String fileName) {
        try {
            return ResponseEntity.ok(this.service.getUrl(fileName).toString());
        } catch (URISyntaxException e) {
            return ResponseEntity.status(500).body("Error while retrieving file " + e.getMessage());
        }
    }

    @GetMapping("/simulate-subscriber-kafka")
    public ResponseEntity<String> kafkaSubscriberSimulator(@RequestBody String json) {
        try {
            
            return ResponseEntity.ok(this.service.kafkaSubcriberSimulator(json));
        } catch (URISyntaxException e) {
            return ResponseEntity.status(500).body("Error while retrieving file " + e.getMessage());
        }
    }

}
