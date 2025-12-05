package com.satya.microservices.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ConversionRequest {

	private String fromCurrency;
	private String toCurrency;
	private Double quantity;
	private String email;
    
}
