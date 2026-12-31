package com.eliabsilva.ecommerce.billing.domain.model;

import java.math.BigDecimal;

public record OrderItem(Long code, String descrition, BigDecimal unitPrice, Integer quantity,BigDecimal total) {

}
