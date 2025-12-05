package com.satya.emailsending.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.satya.emailsending.config.RabbitMQConfig;
import com.satya.emailsending.models.Message;

@Service
public class EmailMessageConsumer {

    @Autowired
    private EmailSenderService emailSenderService;
    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void consume(Message emailMessage) {
        System.out.println("📩 Received message for: " + emailMessage.getTo());
        emailSenderService.sendEmailToSender(
            emailMessage.getTo(),
            emailMessage.getSubject(),
            emailMessage.getMessage()
        );
    }

}
