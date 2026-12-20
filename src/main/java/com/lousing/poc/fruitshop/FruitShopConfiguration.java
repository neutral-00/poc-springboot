package com.lousing.poc.fruitshop;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class FruitShopConfiguration {

	@Bean
	public FruitCatalog fruitCatalog() {
		return new FruitCatalog();
	}

	@Bean
	@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
	public FruitOrderDraft fruitOrderDraft() {
		return new FruitOrderDraft();
	}
}
