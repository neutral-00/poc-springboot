# 🍎 1.2.3 Handle multiple Configuration files - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.2.3: Handle multiple Configuration files**.

## ⚙️ Composing fruit-shop configuration

The shop separates bean definitions by concern:

- `FruitCatalogConfiguration` defines fruit prices.
- `FruitInventoryConfiguration` defines available quantities.
- `FruitShopConfiguration` composes both using `@Import`.

The catalog and inventory configuration classes are outside the `com.lousing.poc` package scanned by `@SpringBootApplication`, so they are not discovered automatically. Importing them makes their beans part of the application context. `@Import` accepts one or more configuration classes.

See [FruitShopConfiguration.java](./src/main/java/com/lousing/poc/fruitshop/FruitShopConfiguration.java), [FruitCatalogConfiguration.java](./src/main/java/com/lousing/fruitshop/catalog/FruitCatalogConfiguration.java), and [FruitInventoryConfiguration.java](./src/main/java/com/lousing/fruitshop/inventory/FruitInventoryConfiguration.java).

## ✅ Verify it

```bash
./mvnw test
```

The tests retrieve both beans from the application context and verify the configured fruit prices and stock.

### 🌐 View test results in a browser

On Linux, run the tests, generate the HTML report, and open it in your default browser:

```bash
./mvnw test surefire-report:report && xdg-open target/reports/surefire.html
```

The report is generated at `target/reports/surefire.html`. If `xdg-open` is unavailable, open that HTML file in a browser manually.

🧑‍💻 For the hands-on exercise, start from `1.2.3-handle-multiple-configuration-files-start`.

🧠 Review the concepts with the [quiz](./quiz.md).
