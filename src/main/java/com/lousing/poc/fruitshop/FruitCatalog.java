package com.lousing.poc.fruitshop;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.Map;

public class FruitCatalog {

	private final Map<String, BigDecimal> pricesPerKilogram;

	public FruitCatalog(Map<String, BigDecimal> pricesPerKilogram) {
		this.pricesPerKilogram = Map.copyOf(pricesPerKilogram);
	}

	public BigDecimal pricePerKilogram(String fruitName) {
		return pricesPerKilogram.get(fruitName.toLowerCase(Locale.ROOT));
	}
}
