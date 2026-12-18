package com.lousing.poc.fruitshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FruitCatalogBeanTest {

	@Autowired
	private FruitCatalog fruitCatalog;

	@Test
	@DisplayName("🍎 provides the apple price")
	void providesTheApplePrice() {
		assertEquals(new BigDecimal("2.50"), fruitCatalog.pricePerKilogram("apple"));
	}

	@Test
	@DisplayName("🍌 provides the banana price")
	void providesTheBananaPrice() {
		assertEquals(new BigDecimal("1.20"), fruitCatalog.pricePerKilogram("banana"));
	}
}
