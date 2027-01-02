package com.eliabsilva.ecommerce.billing.application.ports.input;


import java.io.IOException;
import java.net.URISyntaxException;

import com.eliabsilva.ecommerce.billing.domain.model.BucketFile;

public interface BucketOrchestratorUseCase {
 void uploadFileToS3(BucketFile bucBuketFile) throws IOException;
 String getUrl(String fileName) throws URISyntaxException;
 String kafkaSubcriberSimulator(String json);
}
