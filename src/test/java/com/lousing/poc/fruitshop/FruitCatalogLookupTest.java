package com.lousing.poc.fruitshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FruitCatalogLookupTest {

	@Autowired
	private FruitCatalogLookup fruitCatalogLookup;

	@Test
	@DisplayName("🔎 retrieves the catalog by type")
	void retrievesCatalogByType() {
		assertEquals(new BigDecimal("2.50"),
		        fruitCatalogLookup.findByType().pricePerKilogram("apple"));
	}

	@Test
	@DisplayName("🏷️ retrieves the catalog by name")
	void retrievesCatalogByName() {
		assertEquals(new BigDecimal("1.20"),
		        fruitCatalogLookup.findByName().pricePerKilogram("banana"));
	}
}
