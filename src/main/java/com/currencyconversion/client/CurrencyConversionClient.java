package com.currencyconversion.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.currencyconversion.beans.CurrencyConversion;

@FeignClient(name ="CurrencyExchange", url = "http://localhost:3435")
public interface CurrencyConversionClient {

	@GetMapping("/currency-exchange/from/{from}/to/{to}")
    public CurrencyConversion currencyExchange(@PathVariable String from,
            @PathVariable String to);
	
}
