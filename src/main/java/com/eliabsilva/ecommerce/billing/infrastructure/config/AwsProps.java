package com.eliabsilva.ecommerce.billing.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@Configuration 
@EnableConfigurationProperties 
@ConfigurationProperties (prefix = "aws")
@Data 
public class AwsProps {

    private String region;
    private String accessKeyId;
    private String secretAccessKey;
    private String s3BucketName;


}
