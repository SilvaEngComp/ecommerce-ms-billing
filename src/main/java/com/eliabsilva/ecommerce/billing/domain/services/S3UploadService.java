package com.eliabsilva.ecommerce.billing.domain.services;

import io.awspring.cloud.s3.S3Resource;
import io.awspring.cloud.s3.S3Template;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.eliabsilva.ecommerce.billing.application.ports.input.S3UploadUseCase;
import com.eliabsilva.ecommerce.billing.domain.model.BucketFile;

@Component
public class S3UploadService implements S3UploadUseCase {
    private final S3Template s3Template;

    private final String bucketName;

    public S3UploadService(S3Template s3Template,
            @Value("${spring.cloud.aws.s3.bucket}") String bucketName) {
        this.s3Template = s3Template;
        this.bucketName = bucketName;

    }

    @Override
    public void uploadFile(BucketFile bucketFile) throws IOException {
        try {
            S3Resource resource = s3Template.upload(
                    bucketName,
                    bucketFile.name(),
                    bucketFile.file());

            System.out.println(resource.getURI().toString());

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

   
}
