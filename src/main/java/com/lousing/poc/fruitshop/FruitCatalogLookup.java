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
		return applicationContext.getBean(FruitCatalog.class);
	}

	public FruitCatalog findByName() {
		return applicationContext.getBean("fruitCatalog", FruitCatalog.class);
	}
}
