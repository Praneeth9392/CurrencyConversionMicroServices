package com.satya.microservices.exchange.servie;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import com.satya.microservices.exchange.models.CurrencyExchange;
import com.satya.microservices.exchange.repository.ExchangeRepository;

@Service
public class ExchangeService {

    @Autowired
    private ExchangeRepository exchangeRepository;

    @Cacheable(value = "exchangeRates", key = "#fromCurrency + '_' + #toCurrency")
    public CurrencyExchange getExchangeRate(String fromCurrency, String toCurrency) {
        System.out.println("CALL OF EXCHANGE EXECUTED...");
        return exchangeRepository.findByFromCurrencyAndToCurrency(fromCurrency, toCurrency)
                .orElseThrow(() -> new RuntimeException("Exchange not found"));
    }
}