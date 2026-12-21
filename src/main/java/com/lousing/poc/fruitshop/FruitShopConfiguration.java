package com.lousing.poc.fruitshop;

import java.math.BigDecimal;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FruitShopConfiguration {

	@Bean
	public FruitDiscountPolicy fruitDiscountPolicy() {
		return new FruitDiscountPolicy(new BigDecimal("10"));
	}
}
