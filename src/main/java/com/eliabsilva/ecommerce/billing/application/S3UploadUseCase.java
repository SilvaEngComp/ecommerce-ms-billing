package com.eliabsilva.ecommerce.billing.application;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

public interface S3UploadUseCase {
String uploadFile(String key, MultipartFile file) throws IOException; 
}
