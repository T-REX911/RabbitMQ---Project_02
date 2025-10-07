package com.trex.order_service.publisher;

import com.trex.order_service.config.MessagingConfig;
import com.trex.order_service.dto.Order;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/order")
public class OrderPublisher {

    @Autowired
    private RabbitTemplate template;


    @PostMapping("/{restaurantName}")
    public String bookOrder(@RequestBody Order order, @PathVariable String restaurantName){
        order.setId(UUID.randomUUID().toString());

        template.convertAndSend(MessagingConfig.ORDER_EXCHANGE,MessagingConfig.INVENTORY_ROUTING_KEY,order);
        template.convertAndSend(MessagingConfig.ORDER_EXCHANGE,MessagingConfig.PAYMENT_ROUTING_KEY,order);
        template.convertAndSend(MessagingConfig.ORDER_EXCHANGE,MessagingConfig.SHIPPING_ROUTING_KEY,order);

        return "Success";
    }

}
