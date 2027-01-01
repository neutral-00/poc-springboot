package com.lousing.poc.fruitshop;

import java.math.BigDecimal;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;

public class FruitOfferDefinitionConfigurer implements BeanFactoryPostProcessor {

	@Override
	public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory)
	        throws BeansException {
		beanFactory.getBeanDefinition("fruitOffer").getPropertyValues().add("discountPercentage",
		        new BigDecimal("15"));
	}
}
