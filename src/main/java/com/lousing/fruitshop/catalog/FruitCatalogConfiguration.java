package com.lousing.fruitshop.catalog;

import java.math.BigDecimal;
import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.lousing.poc.fruitshop.FruitCatalog;

@Configuration
public class FruitCatalogConfiguration {

	@Bean
	public FruitCatalog fruitCatalog() {
		return new FruitCatalog(
		        Map.of("apple", new BigDecimal("2.50"), "banana", new BigDecimal("1.20")));
	}
}
