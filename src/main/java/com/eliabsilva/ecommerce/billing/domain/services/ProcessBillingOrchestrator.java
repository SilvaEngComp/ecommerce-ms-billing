package com.eliabsilva.ecommerce.billing.domain.services;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URISyntaxException;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.eliabsilva.ecommerce.billing.application.ports.input.ProcessBillingUseCase;
import com.eliabsilva.ecommerce.billing.application.ports.input.S3RetrieveBillingUseCase;
import com.eliabsilva.ecommerce.billing.application.ports.input.S3UploadUseCase;
import com.eliabsilva.ecommerce.billing.domain.model.BuketFile;


@Service
public class ProcessBillingOrchestrator  implements ProcessBillingUseCase{

private final S3UploadUseCase s3UploadUseCase;
private final S3RetrieveBillingUseCase s3RetrieveBillingUseCase;

public ProcessBillingOrchestrator(S3UploadUseCase s3UploadUseCase, S3RetrieveBillingUseCase s3RetrieveBillingUseCase) {
this.s3UploadUseCase = s3UploadUseCase;
this.s3RetrieveBillingUseCase = s3RetrieveBillingUseCase;
}


@Override
public void uploadFileToS3(MultipartFile file) {
    try (InputStream inputFile = file.getInputStream()){
        MediaType mediaType = MediaType.parseMediaType(file.getContentType());
        var bucketFile = new BuketFile(file.getOriginalFilename(), inputFile,mediaType, file.getSize());
         s3UploadUseCase.uploadFile(bucketFile);
    } catch (IOException e) {
        throw new UncheckedIOException("Failed to upload file to S3", e);
    }
}


@Override
public String getUrl(String fileName) throws URISyntaxException {
    return this.s3RetrieveBillingUseCase.getUrl(fileName);
}
}