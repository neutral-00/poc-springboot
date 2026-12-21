package com.lousing.poc.fruitshop;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FruitShopConfiguration {

	@Bean
	public FruitPriceCatalog fruitPriceCatalog() {
		return new FruitPriceCatalog();
	}

	@Bean
	public FruitOrderService fruitOrderService() {
		return new FruitOrderService();
	}
}
