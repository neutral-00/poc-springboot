package com.lousing.poc.fruitshop;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FruitShopConfiguration {

	@Bean
	public FruitCatalog fruitCatalog() {
		return new FruitCatalog();
	}

	@Bean
	public FruitOrderDraft fruitOrderDraft() {
		return new FruitOrderDraft();
	}
}
