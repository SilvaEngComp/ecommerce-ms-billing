package com.eliabsilva.ecommerce.billing.domain.subscriber.representation;

import java.math.BigDecimal;
import java.util.List;

public record OrderDetailRepresentation(
                Long orderCode, Long clientCode, String name,
                String cpf, String street,
                String houseNumber, String district, String email,
                String phone, String orderDate,
                BigDecimal total,
                List<OrderItemDetailRepresentation> itens) {
}
