package com.lousing.poc.fruitshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FruitOfferPostProcessorTest {

	@Autowired
	private FruitOffer fruitOffer;

	@Test
	@DisplayName("🏷️ applies a bean-definition change before creating the offer")
	void appliesConfiguredDiscountBeforeBeanCreation() {
		assertEquals(new BigDecimal("85.00"), fruitOffer.discountedPrice(new BigDecimal("100.00")));
	}

	@Test
	@DisplayName("🔄 records processing around bean initialization")
	void recordsBeanPostProcessorOrder() {
		assertEquals(List.of("beforeInitialization", "initialization", "afterInitialization"),
		        fruitOffer.getProcessingEvents());
	}
}
