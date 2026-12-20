# 🍎 1.2.3 Handle multiple Configuration files - Starter

## 🎯 Learning objective

Practice the Spring Certified Professional objective **1.2.3: Handle multiple Configuration files**.

## 🛒 Fruit-shop task

The shop keeps fruit prices and stock in separate configuration files:

- `FruitCatalogConfiguration` defines the catalog and its prices.
- `FruitInventoryConfiguration` defines the quantities in stock.

Complete `FruitShopConfiguration` so both sets of beans are loaded into the application context.

## 📚 Just enough theory

- `@Configuration` classes organize related bean definitions.
- `@Import` composes configuration by including one or more configuration classes.
- Spring Boot scans the package of the application class and its subpackages. These two supplied configuration classes are outside `com.lousing.poc`, so component scanning will not find them.

## 🛠️ Your task

1. Add `@Import` to `FruitShopConfiguration`.
2. Import both `FruitCatalogConfiguration` and `FruitInventoryConfiguration`.
3. Run the tests and confirm both configurations contribute their beans.

The root `FruitShopConfiguration` is already discovered by component scanning. The exercise is to import the two external configurations, not to move or recreate them.

## ✅ Check your work

```bash
./mvnw test
```

The tests intentionally fail at first with missing-bean errors because neither external configuration has been imported.

🏁 The completed example is on `1.2.3-handle-multiple-configuration-files`.
