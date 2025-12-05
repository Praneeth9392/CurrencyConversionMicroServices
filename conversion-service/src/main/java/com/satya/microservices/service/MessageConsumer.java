//package com.satya.microservices.service;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.stereotype.Service;
//
//import com.satya.microservices.config.RabbitMQConfig;
//import com.satya.microservices.models.Message;
//
//@Service
//public class MessageConsumer {
//
//    @RabbitListener(queues = RabbitMQConfig.QUEUE)
//    public void receiveMessage(Message message) {
//        System.out.println("Received message: " + message);
//    }
//}