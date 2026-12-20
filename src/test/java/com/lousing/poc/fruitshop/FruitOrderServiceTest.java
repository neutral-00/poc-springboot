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
	@DisplayName("🧾 calculates an order total using the catalog bean")
	void calculatesOrderTotal() {
		assertEquals(new BigDecimal("7.50"),
				fruitOrderService.totalPrice("apple", 3));
	}
}
