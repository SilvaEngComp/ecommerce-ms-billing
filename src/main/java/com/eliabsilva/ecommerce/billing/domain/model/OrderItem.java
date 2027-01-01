package com.eliabsilva.ecommerce.billing.domain.model;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderItem{
    private Long code;
    private String descrition;
    private BigDecimal unitPrice;
    private Integer quantity;
    private BigDecimal total;
}
