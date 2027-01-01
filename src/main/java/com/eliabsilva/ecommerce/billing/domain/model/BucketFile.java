package com.eliabsilva.ecommerce.billing.domain.model;

import java.io.InputStream;

import org.springframework.http.MediaType;

public record BucketFile(String name, InputStream file, MediaType type, long size) {

}
