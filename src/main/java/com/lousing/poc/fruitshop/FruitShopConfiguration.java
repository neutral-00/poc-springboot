package com.lousing.poc.fruitshop;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import com.lousing.fruitshop.catalog.FruitCatalogConfiguration;
import com.lousing.fruitshop.inventory.FruitInventoryConfiguration;

@Configuration
@Import({FruitCatalogConfiguration.class, FruitInventoryConfiguration.class})
public class FruitShopConfiguration {
}
