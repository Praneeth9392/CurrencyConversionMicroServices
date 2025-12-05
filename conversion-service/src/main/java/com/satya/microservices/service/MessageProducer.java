package com.satya.microservices.service;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.satya.microservices.config.RabbitMQConfig;
import com.satya.microservices.models.Message;

@Service
public class MessageProducer {

    @Autowired
    AmqpTemplate amqpTemplate;
    
   
    public void sendConversionMessage(Message emailMessage) {
        amqpTemplate.convertAndSend(
            RabbitMQConfig.EXCHANGE,
            RabbitMQConfig.ROUTING_KEY,
            emailMessage
        );
        System.out.println("✅ Sent message: " + emailMessage);
    }


	
}