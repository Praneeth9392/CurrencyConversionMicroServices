package com.satya.microservices.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.satya.microservices.models.CurrencyExchange;



//@FeignClient(name = "exchange-service", url = "http://localhost:8006") 

@FeignClient(name = "exchange-service") 
public interface FeignClientCode {
	
	 @GetMapping("/api/v1/exchange/from/{from}/to/{to}")
	public  CurrencyExchange getExchangeRate(
	            @PathVariable("from") String fromCurrency,
	            @PathVariable("to") String toCurrency);

}
