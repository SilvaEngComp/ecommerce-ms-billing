package com.eliabsilva.ecommerce.billing.domain.services;

import java.io.IOException;
import org.springframework.web.multipart.MultipartFile;
import com.eliabsilva.ecommerce.billing.application.S3UploadUseCase;
public class BillingService {
private final S3UploadUseCase s3UploadUseCase;
public BillingService(S3UploadUseCase s3UploadUseCase) {
this.s3UploadUseCase = s3UploadUseCase;
}
public String uploadFileToS3(String key, byte[] fileContent) {
    // Convert byte array to MultipartFile
    MultipartFile multipartFile = new MockMultipartFile(key, key, "application/octet-stream", fileContent);
    try {
        return s3UploadUseCase.uploadFile(key, multipartFile);
    } catch (IOException e) {
        throw new RuntimeException("Failed to upload file to S3", e);
    }
}
}