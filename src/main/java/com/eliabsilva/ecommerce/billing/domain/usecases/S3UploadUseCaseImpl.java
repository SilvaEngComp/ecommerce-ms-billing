package com.eliabsilva.ecommerce.billing.domain.usecases;

import io.awspring.cloud.s3.S3Resource;
import io.awspring.cloud.s3.S3Template;

import java.io.IOException;
import java.io.InputStream;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.ByteArrayInputStream;

import com.eliabsilva.ecommerce.billing.application.S3UploadUseCase;

@Service 
public class S3UploadUseCaseImpl implements S3UploadUseCase {
    private final S3Template s3Template;

    @Value("${spring.cloud.aws.s3.bucket}")
    private  String bucketName;

    public S3UploadUseCaseImpl(S3Template s3Template) {
        this.s3Template = s3Template;
    }

    @Override
    public String uploadFile(String key, InputStream content) throws IOException {
            S3Resource resource = s3Template.upload(bucketName, key, content);
            return resource.getURI().toString();
    }
}
