package com.lousing.poc.fruitshop;

import com.lousing.poc.vendor.FruitLabelPrinter;

public class FruitLabelService {

	private final FruitLabelPrinter fruitLabelPrinter;

	public FruitLabelService(FruitLabelPrinter fruitLabelPrinter) {
		this.fruitLabelPrinter = fruitLabelPrinter;
	}

	public String createLabel(String fruitName) {
		return fruitLabelPrinter.createLabel(fruitName);
	}
}
