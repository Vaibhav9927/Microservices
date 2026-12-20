package com.learning;

//import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CurrencyExchangeController {

	@Autowired
    private Environment env;
	
	@Autowired
	private CurrencyExchangeRepository repo;
	@GetMapping("/currency-exchange/from/{from}/to/{to}")
	public CurrencyExchange retrieveValue(@PathVariable String from, @PathVariable String to) {
		
		String environment = env.getProperty("local.server.port");
//		return new CurrencyExchange(1000L,from,to,BigDecimal.valueOf(50),environment );
	CurrencyExchange ex = 	repo.findByFromAndTo(from, to).get();
	 ex.setEnvironment(environment);
	 return ex;
	}
}
