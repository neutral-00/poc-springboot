package com.lousing.poc.fruitshop;

public class FruitOrderDraft {

	private int appleKilograms;

	public void addApples(int kilograms) {
		appleKilograms += kilograms;
	}

	public int appleKilograms() {
		return appleKilograms;
	}
}
