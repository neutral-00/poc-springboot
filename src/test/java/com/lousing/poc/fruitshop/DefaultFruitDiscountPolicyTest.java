package com.lousing.poc.fruitshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DefaultFruitDiscountPolicyTest {

	@Autowired
	private FruitDiscountPolicy fruitDiscountPolicy;

	@Test
	@DisplayName("🏷️ uses the default bulk discount")
	void appliesDefaultDiscount() {
		assertEquals(new BigDecimal("90.00"),
		        fruitDiscountPolicy.discountedPrice(new BigDecimal("100.00")));
	}
}
