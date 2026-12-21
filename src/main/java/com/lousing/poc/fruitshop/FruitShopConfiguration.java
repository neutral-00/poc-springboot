package com.lousing.poc.fruitshop;

import com.lousing.poc.vendor.FruitLabelPrinter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FruitShopConfiguration {

	@Bean
	public FruitLabelPrinter fruitLabelPrinter() {
		return new FruitLabelPrinter();
	}

	@Bean
	public FruitLabelService fruitLabelService(FruitLabelPrinter fruitLabelPrinter) {
		return new FruitLabelService(fruitLabelPrinter);
	}
}
