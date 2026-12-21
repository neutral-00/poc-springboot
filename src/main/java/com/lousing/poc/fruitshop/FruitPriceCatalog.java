package com.lousing.poc.fruitshop;

import java.math.BigDecimal;
import java.util.Map;

public class FruitPriceCatalog {

	private final Map<String, BigDecimal> prices;

	public FruitPriceCatalog(Map<String, BigDecimal> prices) {
		this.prices = prices;
	}

	public Map<String, BigDecimal> getPrices() {
		return prices;
	}
}
