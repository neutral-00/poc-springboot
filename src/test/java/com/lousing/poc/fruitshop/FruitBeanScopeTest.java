package com.lousing.poc.fruitshop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class FruitBeanScopeTest {

	@Autowired
	private ApplicationContext applicationContext;

	@Test
	@DisplayName("🍎 the catalog uses the default singleton scope")
	void catalogUsesSingletonScope() {
		FruitCatalog firstCatalog = applicationContext.getBean(FruitCatalog.class);
		FruitCatalog secondCatalog = applicationContext.getBean(FruitCatalog.class);

		assertSame(firstCatalog, secondCatalog);
	}

	@Test
	@DisplayName("🧺 each order draft has its own prototype state")
	void orderDraftsUsePrototypeScope() {
		FruitOrderDraft firstDraft = applicationContext.getBean(FruitOrderDraft.class);
		FruitOrderDraft secondDraft = applicationContext.getBean(FruitOrderDraft.class);

		firstDraft.addApples(2);

		assertNotSame(firstDraft, secondDraft);
		assertEquals(0, secondDraft.appleKilograms());
	}
}
