package com.eliabsilva.ecommerce.billing.application.ports.input;

import java.io.IOException;
import com.eliabsilva.ecommerce.billing.domain.model.BucketFile;


public interface S3UploadUseCase {
void uploadFile(BucketFile bucketFile) throws IOException; 
}
