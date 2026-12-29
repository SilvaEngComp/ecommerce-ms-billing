package com.eliabsilva.ecommerce.billing.domain.services;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;

import com.eliabsilva.ecommerce.billing.application.S3UploadUseCase;


public class BillingService {
private final S3UploadUseCase s3UploadUseCase;
public BillingService(S3UploadUseCase s3UploadUseCase) {
this.s3UploadUseCase = s3UploadUseCase;
}


public String uploadFileToS3(String key, byte[] fileContent) {
    // Convert byte array to MultipartFile
    
    try(InputStream content = new ByteArrayInputStream(fileContent)) {
        return s3UploadUseCase.uploadFile(key, content);
    } catch (IOException e) {
        throw new RuntimeException("Failed to upload file to S3", e);
    }
}
}