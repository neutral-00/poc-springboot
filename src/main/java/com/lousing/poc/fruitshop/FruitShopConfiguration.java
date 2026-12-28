package com.lousing.poc.fruitshop;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FruitShopConfiguration {

	@Bean(initMethod = "initializeInventory", destroyMethod = "closeInventory")
	public FruitInventory fruitInventory() {
		return new FruitInventory();
	}
}
