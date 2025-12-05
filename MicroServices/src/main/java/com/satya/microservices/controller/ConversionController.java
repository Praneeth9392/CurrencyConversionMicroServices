package com.satya.microservices.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.satya.microservices.models.ConversionResponse;
import com.satya.microservices.models.CurrencyConversion;
import com.satya.microservices.service.ConversionService;

@RestController
public class ConversionController {

    @Autowired
    private ConversionService conversionService;

    @PostMapping("/api/v1/currency/finalAmount")
    public ResponseEntity<ConversionResponse> getData(@RequestBody CurrencyConversion conversion) {
        
        // Call service and get the saved response
        ConversionResponse response = conversionService.getAmount(conversion);

        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "currency converted")
                .body(response);
    }
}
