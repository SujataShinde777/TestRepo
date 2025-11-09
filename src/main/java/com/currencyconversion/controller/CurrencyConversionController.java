package com.currencyconversion.controller;

import java.math.BigDecimal;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.currencyconversion.beans.CurrencyConversion;
import com.currencyconversion.client.CurrencyConversionClient;

@RestController
public class CurrencyConversionController {

	@Autowired
	private CurrencyConversionClient client;
	
	/*
	 * http://localhost:1525/currency-conversionTemplate/from/USA/to/INR/quantity/100
	 */
	@GetMapping("/currency-conversionTemplate/from/{from}/to/{to}/quantity/{quantity}")
	public CurrencyConversion calculateCurrencyConversion(
			@PathVariable String from,
			@PathVariable String to,
			@PathVariable BigDecimal quantity) {
		
		// Map for path variables
		HashMap<String, String> uriVariables = new HashMap<>();
		uriVariables.put("from", from);
		uriVariables.put("to", to);
		
		// Call the currency exchange microservices
		ResponseEntity<CurrencyConversion> response = new RestTemplate()
				.getForEntity("http://localhost:3435/currency-exchange/from/{from}/to/{to}", 
						CurrencyConversion.class, uriVariables);
		
		CurrencyConversion data = response.getBody();
		
		CurrencyConversion conversion = new CurrencyConversion(
				        data.getId(), 
				        to, 
				        from, 
				        data.getConversionMultiple(), 
				        quantity, 
				        quantity.multiply(data.getConversionMultiple()), 
				        data.getEnv());
				return conversion;
	}
	/*
	 * http://localhost:1525/currency-conversionFeignClient/from/USA/to/INR/quantity/100
	 */
	@GetMapping("/currency-conversionFeignClient/from/{from}/to/{to}/quantity/{quantity}")
	public CurrencyConversion calculateCurrencyConversionfeignClient(
			@PathVariable String from,
			@PathVariable String to,
			@PathVariable BigDecimal quantity) {
		
		CurrencyConversion currencyExchange = client.currencyExchange(from, to);
		CurrencyConversion conversion = new CurrencyConversion(
				currencyExchange.getId(), 
		        to, 
		        from, 
		        currencyExchange.getConversionMultiple(), 
		        quantity, 
		        quantity.multiply(currencyExchange.getConversionMultiple()), 
		        currencyExchange.getEnv());
		      return conversion;
	
	}
	
	
	
}
