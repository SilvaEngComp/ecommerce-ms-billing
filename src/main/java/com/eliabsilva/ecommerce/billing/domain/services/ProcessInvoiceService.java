package com.eliabsilva.ecommerce.billing.domain.services;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import com.eliabsilva.ecommerce.billing.application.ports.input.BucketOrchestratorUseCase;
import com.eliabsilva.ecommerce.billing.application.ports.input.GenerateInvoiceUseCase;
import com.eliabsilva.ecommerce.billing.application.ports.input.ProcessInvoiceUseCase;
import com.eliabsilva.ecommerce.billing.domain.model.BucketFile;
import com.eliabsilva.ecommerce.billing.domain.model.Order;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProcessInvoiceService implements ProcessInvoiceUseCase {

    private final GenerateInvoiceUseCase invoiceService;
    private final BucketOrchestratorUseCase buketOchestrator;

    @Override
    public String generate(Order order) {
        try {
            byte[] byteArray = invoiceService.generate(order);

            String fileName = String.format("invoice-order_%d.pdf", order.code());

            var bucketFile = new BucketFile(fileName, new ByteArrayInputStream(byteArray), MediaType.APPLICATION_PDF,
                    byteArray.length);
            buketOchestrator.uploadFileToS3(bucketFile);
            return fileName;
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            throw new RuntimeException();
        }
    }

}
