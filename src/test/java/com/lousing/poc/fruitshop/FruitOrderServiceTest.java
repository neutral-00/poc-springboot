package com.lousing.poc.fruitshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FruitOrderServiceTest {

	@Autowired
	private FruitOrderService fruitOrderService;

	@Test
	@DisplayName("🍎 calculates an order total with the injected price catalog")
	void calculatesSubtotalFromInjectedCatalog() {
		assertEquals(new BigDecimal("6.00"), fruitOrderService.subtotal("apple", 3));
	}
}
