package com.lousing.poc.fruitshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "fruitshop.apple-price=2.00")
class FruitOrderTest {

	@Autowired
	private FruitOrder fruitOrder;

	@Test
	@DisplayName("🍎 calculates the order subtotal using the catalog price")
	void calculatesSubtotalFromCatalogPrice() {
		assertEquals(new BigDecimal("6.00"), fruitOrder.subtotal(3));
	}
}
