package com.lousing.poc.fruitshop;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

@Component
public class FruitPriceFormatter {

	public String format(String fruitName, BigDecimal unitPrice) {
		return fruitName + ": " + unitPrice.toPlainString();
	}
}
