package com.eliabsilva.ecommerce.billing.domain.subscriber.representation;

import java.math.BigDecimal;

public record OrderItemDetailRepresentation(Long codeProduct, String productName, Integer quantity, BigDecimal unitPrice, BigDecimal total) {

}
