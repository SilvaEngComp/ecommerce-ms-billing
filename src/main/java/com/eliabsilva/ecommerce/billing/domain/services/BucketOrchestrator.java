package com.eliabsilva.ecommerce.billing.domain.services;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URISyntaxException;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.eliabsilva.ecommerce.billing.application.ports.input.BucketOrchestratorUseCase;
import com.eliabsilva.ecommerce.billing.application.ports.input.ProcessInvoiceUseCase;
import com.eliabsilva.ecommerce.billing.application.ports.input.S3RetrieveBillingUseCase;
import com.eliabsilva.ecommerce.billing.application.ports.input.S3UploadUseCase;
import com.eliabsilva.ecommerce.billing.domain.mapper.OrderMapper;
import com.eliabsilva.ecommerce.billing.domain.model.BucketFile;
import com.eliabsilva.ecommerce.billing.domain.model.Order;
import com.eliabsilva.ecommerce.billing.domain.subscriber.representation.OrderDetailRepresentation;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.json.JsonMapper;

@Service
@RequiredArgsConstructor
public class BucketOrchestrator implements BucketOrchestratorUseCase {

    private final S3UploadUseCase s3UploadUseCase;
    private final S3RetrieveBillingUseCase s3RetrieveBillingUseCase;

    private final JsonMapper jsonMapper;
    private final ProcessInvoiceUseCase processInvoiceService;
    private final OrderMapper orderMapper;

    @Override
    public void uploadFileToS3(BucketFile bucketFile) throws IOException {
        s3UploadUseCase.uploadFile(bucketFile);
    }

    @Override
    public String getUrl(String fileName) throws URISyntaxException {
        return this.s3RetrieveBillingUseCase.getUrl(fileName);
    }

    @Override
    public String kafkaSubcriberSimulator(String json) {
        try {
            var representation = jsonMapper.readValue(json, OrderDetailRepresentation.class);
            Order order = orderMapper.map(representation);
           return processInvoiceService.generate(order);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }
}