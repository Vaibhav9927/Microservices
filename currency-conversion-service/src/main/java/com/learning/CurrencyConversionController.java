package com.learning;

import java.math.BigDecimal;
//import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
//import org.springframework.web.client.RestTemplate;

@RestController
public class CurrencyConversionController {

	@Autowired
	private CurrencyExchangeProxy proxy;
	
   @Autowired
	private RestClient restClient;
	
	@GetMapping("currency-conversion/from/{from}/to/{to}/quantity/{quantity}")
	public CurrencyConversion caculateAmount(@PathVariable String from, @PathVariable String to, @PathVariable BigDecimal quantity) {
//		return new CurrencyConversion(1001L,from,to,quantity,BigDecimal.ONE,BigDecimal.ONE,"");
		
//		HashMap<String,String> uriVariables = new HashMap<>();
//		uriVariables.put("from", from);
//		uriVariables.put("to", to);
//		
//		
//		ResponseEntity<CurrencyConversion> res = new RestTemplate().getForEntity("http://localhost:8000/currency-exchange/from/{from}/to/{to}",
//				CurrencyConversion.class, uriVariables);
//		CurrencyConversion currencyConversion = res.getBody();
//		
//		
//		return new CurrencyConversion(currencyConversion.getId(),from, to,quantity,
//				currencyConversion.getConversionMultiple(),quantity.multiply(currencyConversion.getConversionMultiple()),currencyConversion.getEnvironment());
//		
//		
//	}
		
	CurrencyConversion currencyConversion = restClient.get().uri("http://localhost:8000/currency-exchange/from/{from}/to/{to}",from,to).retrieve().body(CurrencyConversion.class);
	
	return new CurrencyConversion(currencyConversion.getId(),from,to,quantity,
	currencyConversion.getConversionMultiple(),quantity.multiply(currencyConversion.getConversionMultiple())
	,currencyConversion.getEnvironment() + " " + "Rest Client ");
		
		
	}
	
	@GetMapping("currency-conversion-feign/from/{from}/to/{to}/quantity/{quantity}")
	public CurrencyConversion caculateAmountFeign(@PathVariable String from, @PathVariable String to, @PathVariable BigDecimal quantity) {
		
		
		CurrencyConversion currencyConversion = proxy.retrieveValue(from, to);
		
		return new CurrencyConversion(currencyConversion.getId(),from,to,quantity,currencyConversion.getConversionMultiple(),quantity.multiply(currencyConversion.getConversionMultiple()),currencyConversion.getEnvironment());
	}
}
