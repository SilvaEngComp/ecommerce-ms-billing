package com.eliabsilva.ecommerce.billing.application;

import java.io.IOException;
import java.io.InputStream;


public interface S3UploadUseCase {
String uploadFile(String key, InputStream content) throws IOException; 
}
