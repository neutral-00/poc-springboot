package com.lousing.poc.fruitshop;

import java.math.BigDecimal;
import java.util.Map;

import org.springframework.stereotype.Repository;

@Repository
public class FruitPriceRepository {

	private final Map<String, BigDecimal> prices = Map.of("Apple", new BigDecimal("2.00"));

	public BigDecimal findUnitPrice(String fruitName) {
		BigDecimal price = prices.get(fruitName);
		if (price == null) {
			throw new IllegalArgumentException("Unknown fruit: " + fruitName);
		}
		return price;
	}
}
