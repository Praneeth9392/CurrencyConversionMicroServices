package com.satya.microservices.exchange.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.satya.microservices.exchange.models.CurrencyExchange;

public interface ExchangeRepository extends JpaRepository<CurrencyExchange, Long> {

    Optional<CurrencyExchange> findByFromCurrencyAndToCurrency(String fromCurrency, String toCurrency);
}
