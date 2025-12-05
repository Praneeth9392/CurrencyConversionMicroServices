package com.satya.microservices.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class CurrencyConversion {

	private String fromCurrency;
	private String toCurrency;
	private Double quantity;
}
