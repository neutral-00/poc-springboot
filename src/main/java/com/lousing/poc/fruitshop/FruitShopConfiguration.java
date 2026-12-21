package com.lousing.poc.fruitshop;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FruitShopConfiguration {

	@Bean
	public FruitDiscountPolicy fruitDiscountPolicy(
	        @Value("${fruitshop.bulk-discount-percent}") BigDecimal discountPercentage) {
		return new FruitDiscountPolicy(discountPercentage);
	}
}
