package com.eliabsilva.ecommerce.billing.application.ports.input;

import java.io.IOException;
import com.eliabsilva.ecommerce.billing.domain.model.BuketFile;


public interface S3UploadUseCase {
void uploadFile(BuketFile bucketFile) throws IOException; 
}
