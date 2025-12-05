package com.satya.microservices.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.satya.microservices.models.ConversionRequest;
import com.satya.microservices.models.ConversionResponse;
import com.satya.microservices.models.Message;
import com.satya.microservices.service.ConversionService;
import com.satya.microservices.service.MessageProducer;

@RestController
public class ConversionController {

    @Autowired
    private ConversionService conversionService;

    @Autowired
    private MessageProducer messageProducer;

    @PostMapping("/api/v1/currency/finalAmount")
    public ResponseEntity<ConversionResponse> getData(@RequestBody ConversionRequest conversion) {

        // Step 1️ — Perform conversion logic
        ConversionResponse response = conversionService.getAmount(conversion);

        // Step 2️ — Build message for email service
        Message emailMessage = new Message(
        		
        		conversion.getEmail(), // static receiver (or use conversion.getEmail() if you add it in request)
                "Currency Conversion Successful", // subject
                "Your conversion from " + conversion.getFromCurrency() + " to " + conversion.getToCurrency() +
                " for amount " + conversion.getQuantity() + " resulted in " + response.getFinalAmount()
        );

        // Step 3️ — Send message to RabbitMQ
        messageProducer.sendConversionMessage(emailMessage);

        // Step 4️— Return conversion response
        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "currency converted and message published to RabbitMQ")
                .body(response);
    }
}
