package com.eliabsilva.ecommerce.billing.domain.mapper;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.eliabsilva.ecommerce.billing.domain.model.Client;
import com.eliabsilva.ecommerce.billing.domain.model.Order;
import com.eliabsilva.ecommerce.billing.domain.model.OrderItem;
import com.eliabsilva.ecommerce.billing.domain.subscriber.representation.OrderDetailRepresentation;
import com.eliabsilva.ecommerce.billing.domain.subscriber.representation.OrderItemDetailRepresentation;

@Component
public class OrderMapper {

    public Order map(OrderDetailRepresentation representation){
        Client client = new Client(representation.name(),representation.cpf(),representation.street(), representation.houseNumber(), representation.district(), representation.email(), representation.phone());
        List<OrderItem> itens = representation.itens().stream().map(this::mapItem).collect(Collectors.toList());
        return new Order(representation.orderCode(),client,representation.orderDate(),representation.total(),itens);
    }

    private OrderItem mapItem(OrderItemDetailRepresentation representation){
        return new OrderItem(representation.codeProduct(), representation.productName(), representation.unitPrice(), representation.quantity(),representation.total());
    }
}
