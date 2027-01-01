package com.lousing.poc.fruitshop;

import java.math.BigDecimal;

public class FruitOrderService {

	private final FruitCatalog fruitCatalog;

	public FruitOrderService(FruitCatalog fruitCatalog) {
		this.fruitCatalog = fruitCatalog;
	}

	public BigDecimal totalPrice(String fruitName, int quantityInKilograms) {
		return fruitCatalog.pricePerKilogram(fruitName)
		        .multiply(BigDecimal.valueOf(quantityInKilograms));
	}
}
