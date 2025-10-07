package com.trex.inventory_service.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.trex.inventory_service.dto.Order;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryConsumer {

    @RabbitListener(queues = "inventory-queue")
    public void consumeMessageFromInventoryQueue(String data) throws JsonProcessingException {

        Order order = new Order();
        ObjectMapper mapper = new ObjectMapper();

        order = mapper.readValue(data,order.getClass());

        System.out.println("Message received from inventory queue:");
        System.out.println("Order ID:" + order.getId());
        System.out.println("Order Name:" + order.getName());
        System.out.println("Order Qty:" + order.getQty());
        System.out.println("Order Price:" + order.getPrice());

    }
}
