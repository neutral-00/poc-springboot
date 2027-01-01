package com.lousing.poc.fruitshop;

import org.springframework.stereotype.Service;

@Service
public class FruitPriceService {

	private final FruitPriceRepository fruitPriceRepository;

	private final FruitPriceFormatter fruitPriceFormatter;

	public FruitPriceService(FruitPriceRepository fruitPriceRepository,
	        FruitPriceFormatter fruitPriceFormatter) {
		this.fruitPriceRepository = fruitPriceRepository;
		this.fruitPriceFormatter = fruitPriceFormatter;
	}

	public String displayPrice(String fruitName) {
		return fruitPriceFormatter.format(fruitName, fruitPriceRepository.findUnitPrice(fruitName));
	}
}
