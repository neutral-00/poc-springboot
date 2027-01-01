package com.lousing.poc.fruitshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

class FruitInventoryLifecycleTest {

	@Test
	@DisplayName("🍎 runs initialization callbacks in lifecycle order")
	void runsInitializationCallbacksInOrder() {
		try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(
		        FruitShopConfiguration.class)) {
			FruitInventory inventory = context.getBean(FruitInventory.class);

			assertEquals(
			        List.of("constructor", "postConstruct", "afterPropertiesSet", "customInit"),
			        inventory.getLifecycleEvents());
		}
	}

	@Test
	@DisplayName("🧹 runs destruction callbacks in lifecycle order")
	void runsDestructionCallbacksInOrder() {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(
		        FruitShopConfiguration.class);
		FruitInventory inventory = context.getBean(FruitInventory.class);

		context.close();

		assertEquals(List.of("constructor", "postConstruct", "afterPropertiesSet", "customInit",
		        "preDestroy", "destroy", "customDestroy"), inventory.getLifecycleEvents());
	}
}
