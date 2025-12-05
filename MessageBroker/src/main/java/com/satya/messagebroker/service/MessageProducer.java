package com.satya.messagebroker.service;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.satya.messagebroker.models.Message;
import com.satya.messagebroker.config.RabbitMQConfig;

@Service
public class MessageProducer {
	
    @Autowired
    private AmqpTemplate rabbitTemplate;

    public void sendMessage(Message message) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, message.getMessage());
        System.out.println("Message sent: " + message.getMessage());
    }
}
