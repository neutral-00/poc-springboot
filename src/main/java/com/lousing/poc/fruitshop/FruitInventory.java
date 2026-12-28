package com.lousing.poc.fruitshop;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class FruitInventory implements InitializingBean, DisposableBean {

	private final List<String> lifecycleEvents = new ArrayList<>();

	public FruitInventory() {
		lifecycleEvents.add("constructor");
	}

	@PostConstruct
	public void loadInventory() {
		lifecycleEvents.add("postConstruct");
	}

	@PreDestroy
	public void releaseInventory() {
		lifecycleEvents.add("preDestroy");
	}

	@Override
	public void afterPropertiesSet() {
		lifecycleEvents.add("afterPropertiesSet");
	}

	public void initializeInventory() {
		lifecycleEvents.add("customInit");
	}

	@Override
	public void destroy() {
		lifecycleEvents.add("destroy");
	}

	public void closeInventory() {
		lifecycleEvents.add("customDestroy");
	}

	public List<String> getLifecycleEvents() {
		return List.copyOf(lifecycleEvents);
	}
}
