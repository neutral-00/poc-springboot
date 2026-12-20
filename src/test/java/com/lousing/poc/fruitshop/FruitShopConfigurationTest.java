package com.lousing.poc.fruitshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class FruitShopConfigurationTest {

	@Autowired
	private ApplicationContext applicationContext;

	@Test
	@DisplayName("🍎 loads the catalog configuration")
	void loadsFruitCatalog() {
		FruitCatalog fruitCatalog = applicationContext.getBean(FruitCatalog.class);

		assertEquals(new BigDecimal("2.50"), fruitCatalog.pricePerKilogram("apple"));
	}

	@Test
	@DisplayName("📦 loads the inventory configuration")
	void loadsFruitInventory() {
		FruitInventory fruitInventory = applicationContext.getBean(FruitInventory.class);

		assertEquals(12, fruitInventory.quantityOf("apple"));
	}
}
