package com.satya.messagebroker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.satya.messagebroker.models.Message;
import com.satya.messagebroker.service.MessageProducer;

@RestController
@RequestMapping("/api")
public class MessageBrokerController {
	
    @Autowired
    private MessageProducer messageProducer;

    @PostMapping("/send/message")
    public ResponseEntity<String> sendMessage(@RequestBody Message message) {
        messageProducer.sendMessage(message);
        return ResponseEntity.ok("Message sent successfully!");
    }
}
