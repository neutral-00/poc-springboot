package com.lousing.poc.fruitshop;

import java.util.Collections;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class FruitInventory {

	private List<String> availableFruits = Collections.emptyList();

	private boolean closed;

	@PostConstruct
	public void loadInventory() {
		availableFruits = List.of("Apple", "Banana");
	}

	@PreDestroy
	public void releaseInventory() {
		availableFruits = Collections.emptyList();
		closed = true;
	}

	public List<String> getAvailableFruits() {
		return availableFruits;
	}

	public boolean isClosed() {
		return closed;
	}
}
