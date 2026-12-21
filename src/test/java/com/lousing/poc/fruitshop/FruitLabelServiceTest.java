package com.lousing.poc.fruitshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FruitLabelServiceTest {

	@Autowired
	private FruitLabelService fruitLabelService;

	@Test
	@DisplayName("🍎 creates a label using the vendor printer")
	void createsFruitLabel() {
		assertEquals("Fresh Apple", fruitLabelService.createLabel("Apple"));
	}
}
