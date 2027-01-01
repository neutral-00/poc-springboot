package com.lousing.poc.fruitshop;

import java.math.BigDecimal;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FruitShopConfiguration {

	@Bean
	public FruitPriceCatalog fruitPriceCatalog(
	        @Value("${fruitshop.apple-price}") BigDecimal applePrice) {
		return new FruitPriceCatalog(Map.of("apple", applePrice));
	}

	@Bean
	public FruitOrder fruitOrder(
	        @Value("#{fruitPriceCatalog.prices['apple']}") BigDecimal appleUnitPrice) {
		return new FruitOrder(appleUnitPrice);
	}
}
