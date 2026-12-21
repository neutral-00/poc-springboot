package com.lousing.poc.fruitshop;

import java.math.BigDecimal;

public class FruitOrder {

	private final BigDecimal appleUnitPrice;

	public FruitOrder(BigDecimal appleUnitPrice) {
		this.appleUnitPrice = appleUnitPrice;
	}

	public BigDecimal subtotal(int appleQuantity) {
		return appleUnitPrice.multiply(BigDecimal.valueOf(appleQuantity));
	}
}
