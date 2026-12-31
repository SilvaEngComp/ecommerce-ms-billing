package com.eliabsilva.ecommerce.billing.domain.services;

import org.springframework.stereotype.Component;

import com.eliabsilva.ecommerce.billing.application.ports.input.GenerateInvoiceUseCase;
import com.eliabsilva.ecommerce.billing.domain.model.Order;

@Component
public class InvoiceGeneratorService implements GenerateInvoiceUseCase{

    @Override
    public void generate(Order order) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'generate'");
    }

}
