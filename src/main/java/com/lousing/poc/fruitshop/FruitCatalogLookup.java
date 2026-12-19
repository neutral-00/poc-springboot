package com.lousing.poc.fruitshop;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class FruitCatalogLookup {

	private final ApplicationContext applicationContext;

	public FruitCatalogLookup(ApplicationContext applicationContext) {
		this.applicationContext = applicationContext;
	}

	public FruitCatalog findByType() {
		throw new UnsupportedOperationException("Complete the type-based lookup");
	}

	public FruitCatalog findByName() {
		throw new UnsupportedOperationException("Complete the name-based lookup");
	}
}
