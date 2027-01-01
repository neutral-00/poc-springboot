package com.lousing.poc.fruitshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "fruitshop.bulk-discount-percent=15")
class FruitDiscountPolicyTest {

	@Autowired
	private FruitDiscountPolicy fruitDiscountPolicy;

	@Test
	@DisplayName("🏷️ uses the externally configured bulk discount")
	void appliesConfiguredDiscount() {
		assertEquals(new BigDecimal("85.00"),
		        fruitDiscountPolicy.discountedPrice(new BigDecimal("100.00")));
	}
}
