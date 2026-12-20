package com.learning;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CurrencyExchangeRepository extends  JpaRepository<CurrencyExchange, Long>{

	public Optional<CurrencyExchange> findByFromAndTo(String from,String to);
}
