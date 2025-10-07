package com.trex.order_service.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MessagingConfig {

    // Exchange
    public static final String ORDER_EXCHANGE = "order-exchange";

    // Queues
    public static final String INVENTORY_QUEUE = "inventory-queue";
    public static final String PAYMENT_QUEUE = "payment-queue";
    public static final String SHIPPING_QUEUE = "shipping-queue";

    // Routing keys
    public static final String INVENTORY_ROUTING_KEY = "order.inventory";
    public static final String PAYMENT_ROUTING_KEY = "order.payment";
    public static final String SHIPPING_ROUTING_KEY = "order.shipping";

    //defining exchange
    @Bean
    public TopicExchange exchange(){
        return new TopicExchange(ORDER_EXCHANGE);
    }

    //defining queues
    @Bean
    public Queue inventoryQueue(){
        return new Queue(INVENTORY_QUEUE);
    }

    @Bean
    public Queue paymentQueue(){
        return new Queue(PAYMENT_QUEUE);
    }
    @Bean
    public Queue shippingQueue(){
        return new Queue(SHIPPING_QUEUE);
    }


    //defining binding
    @Bean
    public Binding inventoryBinding(Queue inventoryQueue, TopicExchange exchange){
        return BindingBuilder.bind(inventoryQueue).to(exchange).with(INVENTORY_ROUTING_KEY);
    }

    @Bean
    public Binding paymentBinding(Queue paymentQueue, TopicExchange exchange){
        return BindingBuilder.bind(paymentQueue).to(exchange).with(PAYMENT_ROUTING_KEY);
    }
    @Bean
    public Binding shippingBinding(Queue shippingQueue, TopicExchange exchange){
        return BindingBuilder.bind(shippingQueue).to(exchange).with(SHIPPING_ROUTING_KEY);
    }

    @Bean
    public MessageConverter converter(){
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public AmqpTemplate template(ConnectionFactory connectionFactory){
        final RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(converter());
        return rabbitTemplate;
    }
}
