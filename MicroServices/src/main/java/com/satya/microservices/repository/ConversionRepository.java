package com.satya.microservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.satya.microservices.models.ConversionResponse;


@Repository
public interface ConversionRepository extends JpaRepository<ConversionResponse, Long>{

}
