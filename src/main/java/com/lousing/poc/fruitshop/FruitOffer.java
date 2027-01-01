package com.lousing.poc.fruitshop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.InitializingBean;

public class FruitOffer implements InitializingBean {

	private BigDecimal discountPercentage = new BigDecimal("10");

	private final List<String> processingEvents = new ArrayList<>();

	public void setDiscountPercentage(BigDecimal discountPercentage) {
		this.discountPercentage = discountPercentage;
	}

	public BigDecimal discountedPrice(BigDecimal subtotal) {
		BigDecimal discountRate = discountPercentage.movePointLeft(2);
		return subtotal.multiply(BigDecimal.ONE.subtract(discountRate)).setScale(2,
		        RoundingMode.HALF_UP);
	}

	@Override
	public void afterPropertiesSet() {
		processingEvents.add("initialization");
	}

	public void recordProcessingEvent(String event) {
		processingEvents.add(event);
	}

	public List<String> getProcessingEvents() {
		return List.copyOf(processingEvents);
	}
}
