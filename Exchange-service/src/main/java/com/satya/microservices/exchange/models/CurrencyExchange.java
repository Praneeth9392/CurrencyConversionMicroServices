package com.satya.microservices.exchange.models;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Entity
public class CurrencyExchange  implements Serializable{
    @Id
    private long id;
    private String fromCurrency;
    private String toCurrency;
    private double exchangeRate;
    
}
