package com.lousing.poc.fruitshop;

import java.util.Locale;
import java.util.Map;

public class FruitInventory {

	private final Map<String, Integer> quantitiesByFruit;

	public FruitInventory(Map<String, Integer> quantitiesByFruit) {
		this.quantitiesByFruit = Map.copyOf(quantitiesByFruit);
	}

	public int quantityOf(String fruitName) {
		return quantitiesByFruit.get(fruitName.toLowerCase(Locale.ROOT));
	}
}
