package com.lousing.poc.fruitshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FruitPriceServiceTest {

	@Autowired
	private FruitPriceService fruitPriceService;

	@Test
	@DisplayName("🍎 displays a fruit price using scanned stereotype beans")
	void displaysFruitPrice() {
		assertEquals("Apple: 2.00", fruitPriceService.displayPrice("Apple"));
	}
}
