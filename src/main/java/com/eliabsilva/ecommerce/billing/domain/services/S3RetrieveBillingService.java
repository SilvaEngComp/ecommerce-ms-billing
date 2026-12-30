package com.eliabsilva.ecommerce.billing.domain.services;

import java.net.URISyntaxException;
import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.eliabsilva.ecommerce.billing.application.ports.input.S3RetrieveBillingUseCase;

import io.awspring.cloud.s3.S3Template;

@Component
public class S3RetrieveBillingService implements S3RetrieveBillingUseCase {
    private final S3Template s3Template;

    private final String bucketName;

    public S3RetrieveBillingService(S3Template s3Template, @Value("${spring.cloud.aws.s3.bucket}") String bucketName) {
        this.s3Template = s3Template;
        this.bucketName = bucketName;
    }

    @Override
    public String getUrl(String fileName) throws URISyntaxException {
        return this.s3Template.createSignedGetURL(bucketName, fileName, Duration.ofHours(1)).toString();
    }

}
