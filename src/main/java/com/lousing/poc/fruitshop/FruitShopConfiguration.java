package com.lousing.poc.fruitshop;

import java.math.BigDecimal;
import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FruitShopConfiguration {

	@Bean
	public FruitCatalog fruitCatalog() {
		return new FruitCatalog(
		        Map.of("apple", new BigDecimal("2.50"), "banana", new BigDecimal("1.20")));
	}

	@Bean
	public FruitOrderService fruitOrderService() {
		throw new UnsupportedOperationException("Complete the bean dependency");
	}
}
