package com.lousing.poc.fruitshop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

class FruitInventoryLifecycleTest {

	@Test
	@DisplayName("🍎 loads fruit inventory after bean creation")
	void loadsInventoryAfterBeanCreation() {
		try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(
		        FruitShopConfiguration.class)) {
			FruitInventory inventory = context.getBean(FruitInventory.class);

			assertEquals(List.of("Apple", "Banana"), inventory.getAvailableFruits());
		}
	}

	@Test
	@DisplayName("🧹 releases fruit inventory when the context closes")
	void releasesInventoryWhenContextCloses() {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(
		        FruitShopConfiguration.class);
		FruitInventory inventory = context.getBean(FruitInventory.class);

		context.close();

		assertTrue(inventory.isClosed());
	}
}
