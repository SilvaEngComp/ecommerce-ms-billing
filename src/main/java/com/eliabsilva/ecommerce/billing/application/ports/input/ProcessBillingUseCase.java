package com.eliabsilva.ecommerce.billing.application.ports.input;


import org.springframework.web.multipart.MultipartFile;

public interface ProcessBillingUseCase {
 void uploadFileToS3(MultipartFile file);
 String getUrl(String fileName);

}
