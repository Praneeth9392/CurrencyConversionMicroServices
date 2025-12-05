package com.satya.microservices.exchange.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


import com.satya.microservices.exchange.models.CurrencyExchange;
import com.satya.microservices.exchange.repository.ExchangeRepository;
import com.satya.microservices.exchange.servie.ExchangeService;



@RestController
public class ExchangeController {

  
    @Autowired
    ExchangeService exchangeService;

    @GetMapping("/api/v1/exchange/from/{from}/to/{to}")
    public ResponseEntity<CurrencyExchange> getExchangeRate(
            @PathVariable("from") String fromCurrency,
            @PathVariable("to") String toCurrency) {
    	
    	
    	
    	//System.out.println("CALL OF EXCHANGE CONTROLLER EXECUTED...");
      CurrencyExchange exchangeRate =   exchangeService.getExchangeRate(fromCurrency, toCurrency);
      
      return ResponseEntity.status(HttpStatus.OK)
    		               .header("info", "successfully Retrived")
    		               .body(exchangeRate);
    	
 
    }
}
