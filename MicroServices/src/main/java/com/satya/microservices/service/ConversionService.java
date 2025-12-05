package com.satya.microservices.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.satya.microservices.models.ConversionResponse;
import com.satya.microservices.models.CurrencyConversion;
import com.satya.microservices.repository.ConversionRepository;

@Service
public class ConversionService {

    @Autowired
    private ConversionRepository conversionRepository;

    public ConversionResponse getAmount(CurrencyConversion conversion) {

        double currencyRate = 87.69;
        double finalAmt = currencyRate * conversion.getQuantity();

        // Format date-time as a readable string
        String formattedDateTime = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        ConversionResponse response = new ConversionResponse();
        response.setFromCurrency(conversion.getFromCurrency());
        response.setToCurrency(conversion.getToCurrency());
        response.setQuantity(conversion.getQuantity());
        response.setConverstionRate(currencyRate);
        response.setFinalAmount(finalAmt);
        response.setDateTime(formattedDateTime);

        return conversionRepository.save(response);
    }
}
