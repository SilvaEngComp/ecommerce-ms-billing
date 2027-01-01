package com.eliabsilva.ecommerce.billing.domain.model;

import java.math.BigDecimal;
import java.util.List;

public record Order(Long code, Client client, String date, BigDecimal total, List<OrderItem> itens) {

}
