package com.lousing.poc.fruitshop;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FruitDiscountPolicy {

	private final BigDecimal discountPercentage;

	public FruitDiscountPolicy(BigDecimal discountPercentage) {
		this.discountPercentage = discountPercentage;
	}

	public BigDecimal discountedPrice(BigDecimal subtotal) {
		BigDecimal discountRate = discountPercentage.movePointLeft(2);
		return subtotal.multiply(BigDecimal.ONE.subtract(discountRate)).setScale(2,
		        RoundingMode.HALF_UP);
	}
}
