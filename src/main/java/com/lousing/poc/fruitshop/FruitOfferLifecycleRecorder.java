package com.lousing.poc.fruitshop;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

public class FruitOfferLifecycleRecorder implements BeanPostProcessor {

	@Override
	public Object postProcessBeforeInitialization(Object bean, String beanName)
	        throws BeansException {
		if (bean instanceof FruitOffer fruitOffer) {
			fruitOffer.recordProcessingEvent("beforeInitialization");
		}
		return bean;
	}

	@Override
	public Object postProcessAfterInitialization(Object bean, String beanName)
	        throws BeansException {
		if (bean instanceof FruitOffer fruitOffer) {
			fruitOffer.recordProcessingEvent("afterInitialization");
		}
		return bean;
	}
}
