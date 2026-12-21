package com.lousing.poc.fruitshop;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;

public class FruitOrderService {

	private FruitPriceCatalog fruitPriceCatalog;

	@Autowired
	public void setFruitPriceCatalog(FruitPriceCatalog fruitPriceCatalog) {
		this.fruitPriceCatalog = fruitPriceCatalog;
	}

	public BigDecimal subtotal(String fruitName, int quantity) {
		return fruitPriceCatalog.unitPrice(fruitName).multiply(BigDecimal.valueOf(quantity));
	}
}
