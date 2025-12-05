package com.satya.microservices.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
//import org.springframework.web.reactive.function.client.WebClient;

import com.satya.microservices.models.ConversionResponse;
import com.satya.microservices.feign.FeignClientCode;
import com.satya.microservices.models.ConversionRequest;
import com.satya.microservices.models.CurrencyExchange;
import com.satya.microservices.models.Message;
import com.satya.microservices.repository.ConversionRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class ConversionService {

    @Autowired
    private ConversionRepository conversionRepository;
    
    @Autowired
   private FeignClientCode feignClientCode; 
    
    
//    @Autowired
//    RestTemplate restTemplate;
    
    
//    @Autowired
//    private WebClient.Builder webClientBuilder;
//    
   
    
    
    @CircuitBreaker(name = "exchangeService", fallbackMethod = "fallBackGetAmount")
    
    
   
    public ConversionResponse getAmount(ConversionRequest request) {
 
    	
    	                       //REST TEMPLATE USING IP ADDRESS http://localhost:8006/api/v1/exchange/from/{from}/to/{to}
        // create RestTemplate object
//        RestTemplate restTemplate = new RestTemplate();
//
//        // call currency-exchange microservice using 'from' and 'to' from the request
//        ResponseEntity<CurrencyExchange> currencyDetails =
//                restTemplate.getForEntity(
//                        "http://localhost:8006/api/v1/exchange/from/" +
//                        		 request.getFromCurrency() + "/to/" +
//                                request.getToCurrency(),
//                        CurrencyExchange.class);
//
//        double exchangeRate = currencyDetails.getBody().getExchangeRate();
    	
    	
    	
    	
    	
    	
    	//REST TEMPLATE USING MICROSERVICE NAME OR APPLICATION NAME
    	
    	
   	        // call currency-exchange microservice using 'from' and 'to' from the request
//    	ResponseEntity<CurrencyExchange> currencyDetails =
//										    		    restTemplate.getForEntity(
//										    		        "http://exchange-service/api/v1/exchange/from/" +
//										    		        request.getFromCurrency() + "/to/" +
//										    		        request.getToCurrency(),
//										    		        CurrencyExchange.class);
//
//    
//   	        double exchangeRate = currencyDetails.getBody().getExchangeRate();
    	
    	
    	
    	
       
       
                                //WEB-CLIENT
//       WebClient webClient = WebClient.create("http://localhost:8006");
//       
//       CurrencyExchange exchangeDetails = webClient.get()
//                .uri("/api/v1/exchange/from/{from}/to/{to}",
//                		request.getFromCurrency(),
//                		request.getToCurrency())
//                .retrieve()
//                .bodyToMono(CurrencyExchange.class)
//                .block();
//         
//        double exchangeRate =   exchangeDetails.getExchangeRate();
//   	        

    	
    	// WEB CLIENT USING APPLICATION NAME
//    	 CurrencyExchange exchangeDetails = webClientBuilder.build()
//    	            .get()
//    	            .uri("http://exchange-service/api/v1/exchange/from/{from}/to/{to}",
//    	                 request.getFromCurrency(),
//    	                 request.getToCurrency())
//    	            .retrieve()
//    	            .bodyToMono(CurrencyExchange.class)
//    	            .block();
//
//    	    double exchangeRate = exchangeDetails.getExchangeRate();
    	
    	
    	
    	
    	
    	
                                          //FEIGN-CLEINT using ip address 
		//After Autowired feignClientCode
		//CurrencyExchange exchangeDetails = feignClientCode.getExchangeRate(request.getFromCurrency() , request.getToCurrency());
		//
		//double exchangeRate = exchangeDetails.getExchangeRate(); 
    	
    	
		                                    //FEIGN-CLEINT USING APPLICATION NAME
		        //After Autowired feignClientCode
		CurrencyExchange exchangeDetails = feignClientCode.getExchangeRate(request.getFromCurrency() , request.getToCurrency());
		
		double exchangeRate = exchangeDetails.getExchangeRate();
		
		
		
		
		
        
        
        double finalAmt = exchangeRate *  request.getQuantity();

        String formattedDateTime = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        ConversionResponse response = new ConversionResponse();
        response.setFromCurrency( request.getFromCurrency());
        response.setToCurrency( request.getToCurrency());
        response.setQuantity( request.getQuantity());
        response.setConverstionRate(exchangeRate);
        response.setFinalAmount(finalAmt);
        response.setDateTime(formattedDateTime);
        response.setEmail(request.getEmail());

        return conversionRepository.save(response);
    }
    
    
    
	  public ConversionResponse fallBackGetAmount(ConversionRequest request, Throwable throwable) {
	    	 
	    	
	                     //FEIGN-CLEINT USING APPLICATION NAME for communication
	 //After Autowired feignClientCode
	//CurrencyExchange exchangeDetails = feignClientCode.getExchangeRate(request.getFromCurrency() , request.getToCurrency());
	//double exchangeRate = exchangeDetails.getExchangeRate();
	
	
			double exchangeRate = 1.0; // DUMMY EXCHANGE RATE
			
			double finalAmt = exchangeRate *  request.getQuantity();
			
			String formattedDateTime = LocalDateTime.now()
			.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
			
			ConversionResponse response = new ConversionResponse();
			response.setFromCurrency( request.getFromCurrency());
			response.setToCurrency( request.getToCurrency());
			response.setQuantity( request.getQuantity());
			response.setConverstionRate(exchangeRate);
			response.setFinalAmount(finalAmt);
			response.setDateTime(formattedDateTime);
			
			return conversionRepository.save(response);
			
	   }
    
 
    
}
