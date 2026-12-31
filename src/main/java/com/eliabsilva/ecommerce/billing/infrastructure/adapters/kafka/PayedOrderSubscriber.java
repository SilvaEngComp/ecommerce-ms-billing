package com.eliabsilva.ecommerce.billing.infrastructure.adapters.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.eliabsilva.ecommerce.billing.domain.mapper.OrderMapper;
import com.eliabsilva.ecommerce.billing.domain.model.Order;
import com.eliabsilva.ecommerce.billing.domain.services.InvoiceGeneratorService;
import com.eliabsilva.ecommerce.billing.domain.subscriber.representation.OrderDetailRepresentation;

import lombok.AllArgsConstructor;
import tools.jackson.databind.json.JsonMapper;

@Component
@AllArgsConstructor
public class PayedOrderSubscriber {
    private final JsonMapper jsonMapper;
    private final InvoiceGeneratorService service;
    private final OrderMapper orderMapper;


    // public PayedOrderSubscriber(JsonMapper objectMapper, InvoiceGeneratorService invoiceGeneratorService,OrderMapper orderMapper){
    //     this.jsonMapper = objectMapper;
    //     this.service = invoiceGeneratorService;
    //     this.orderMapper = orderMapper;
    // }

    @KafkaListener(groupId = "${spring.kafka.consumer.groupId}", topics="${spring.config.kafka.topics.payed-orders}")
    public void listen(String json){
        try{
            var representation = jsonMapper.readValue(json,OrderDetailRepresentation.class);
            Order order = orderMapper.map(representation);
            service.generate(order);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
