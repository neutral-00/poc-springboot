package com.lousing.fruitshop.inventory;

import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.lousing.poc.fruitshop.FruitInventory;

@Configuration
public class FruitInventoryConfiguration {

	@Bean
	public FruitInventory fruitInventory() {
		return new FruitInventory(Map.of(
				"apple", 12,
				"banana", 8));
	}
}
