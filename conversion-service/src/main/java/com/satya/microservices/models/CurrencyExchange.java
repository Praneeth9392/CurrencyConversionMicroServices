package com.satya.microservices.models;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Entity
public class CurrencyExchange {
    @Id
    private long id;
    private String fromCurrency;
    private String toCurrency;
    private double exchangeRate;
    
}
