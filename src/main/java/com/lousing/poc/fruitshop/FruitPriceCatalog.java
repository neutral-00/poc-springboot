package com.lousing.poc.fruitshop;

import java.math.BigDecimal;

public class FruitPriceCatalog {

	public BigDecimal unitPrice(String fruitName) {
		if ("apple".equals(fruitName)) {
			return new BigDecimal("2.00");
		}
		throw new IllegalArgumentException("Unknown fruit: " + fruitName);
	}
}
