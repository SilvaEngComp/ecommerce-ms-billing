package com.eliabsilva.ecommerce.billing.application.ports.input;

import com.eliabsilva.ecommerce.billing.domain.model.Order;

public interface ProcessInvoiceUseCase {
    String generate(Order order);
}
