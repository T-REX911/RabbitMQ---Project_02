package com.trex.shipping_service.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.trex.shipping_service.dto.Order;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ShippingConsumer {

    @RabbitListener(queues = "shipping-queue")
    public void consumeMessageFromPaymentQueue(String data) throws JsonProcessingException {

        Order order = new Order();
        ObjectMapper mapper = new ObjectMapper();

        order = mapper.readValue(data,order.getClass());

        System.out.println("Message received from shipping queue:");
        System.out.println("Order ID:" + order.getId());
        System.out.println("Order Name:" + order.getName());
        System.out.println("Order Qty:" + order.getQty());
        System.out.println("Order Price:" + order.getPrice());

    }
}
