package com.eliabsilva.ecommerce.billing.infrastructure.config;

import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonInclude;

import tools.jackson.databind.DeserializationFeature;

@Configuration
public class JsonConfig {
  @Bean
    public JsonMapperBuilderCustomizer jsonMapperCustomizer() {
        return builder -> builder
            .changeDefaultPropertyInclusion(
                inclusion -> inclusion.withValueInclusion(
                    JsonInclude.Include.NON_NULL
                )
            )
            .disable(
                DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,
                DeserializationFeature.FAIL_ON_UNEXPECTED_VIEW_PROPERTIES
            );
    }
}
