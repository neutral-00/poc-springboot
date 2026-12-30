package com.lousing.poc.fruitshop;

import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FruitShopConfiguration {

	@Bean
	public FruitOffer fruitOffer() {
		return new FruitOffer();
	}

	@Bean
	public static BeanFactoryPostProcessor fruitOfferDefinitionConfigurer() {
		return new FruitOfferDefinitionConfigurer();
	}

	@Bean
	public static BeanPostProcessor fruitOfferLifecycleRecorder() {
		return new FruitOfferLifecycleRecorder();
	}
}
