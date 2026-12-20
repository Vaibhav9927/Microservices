package com.learning;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
//import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
//import io.github.resilience4j.retry.annotation.Retry;

@RestController
public class CircuitBreakerController {

	@Autowired
	private RestClient restClient;
	
	
	private Logger logger = LoggerFactory.getLogger(CircuitBreakerController.class);
	
	
//	@Retry(name="sample-api", fallbackMethod = "hardCoded" )
//	@CircuitBreaker(name="default", fallbackMethod = "hardCoded")
	@RateLimiter(name="default")
	@Bulkhead(name="default")
	@GetMapping("/sample-api")
	public String getResult() {
		
		logger.info("Request arrived");
//		return restClient.get().uri("http://localhost:8080/br").retrieve().body(String.class);
		
		return "Response ";
	}
	
	public String hardCoded(Exception e) {
		return "Response Error";
	}
}
