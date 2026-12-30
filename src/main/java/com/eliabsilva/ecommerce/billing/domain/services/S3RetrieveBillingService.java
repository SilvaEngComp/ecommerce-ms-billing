package com.eliabsilva.ecommerce.billing.domain.services;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.eliabsilva.ecommerce.billing.application.ports.input.S3RetrieveBillingUseCase;

import io.awspring.cloud.s3.S3Template;

@Component
public class S3RetrieveBillingService implements S3RetrieveBillingUseCase {
  private final S3Template s3Template;

    @Value("${spring.cloud.aws.s3.bucket}")
    private  String bucketName;

    public S3RetrieveBillingService(S3Template s3Template) {
        this.s3Template = s3Template;
    }

    @Override
    public String getUrl(String fileName) {
        return this.s3Template.createSignedGetURL(bucketName,fileName, Duration.ofHours(1)).getPath();
    }

}
