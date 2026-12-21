# 🍎 1.3.3 Use the Spring Expression Language (SpEL) - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.3.3: Use the Spring Expression Language (SpEL)**.

## 🛒 Fruit-shop task

The shop's apple price is held in its price catalog, and checkout uses SpEL to read the apple price from the catalog bean when creating an order.

## 📚 Just enough theory

- SpEL evaluates expressions at runtime.
- In Spring configuration, `@Value("#{...}")` can evaluate SpEL expressions.
- An expression can reference a bean, read its properties, and access a map entry, for example `#{fruitPriceCatalog.prices['apple']}`.

## ⚙️ How it works

`FruitShopConfiguration` creates a catalog bean whose apple price comes from configuration. The `fruitOrder` bean uses `@Value("#{fruitPriceCatalog.prices['apple']}")` to resolve that bean's `prices` property and retrieve the `apple` map entry. This lets checkout use the current catalog price rather than a hardcoded value.

The test overrides the apple price to `2.00` and verifies that three apples cost `6.00`. See [FruitShopConfiguration.java](./src/main/java/com/lousing/poc/fruitshop/FruitShopConfiguration.java), [FruitPriceCatalog.java](./src/main/java/com/lousing/poc/fruitshop/FruitPriceCatalog.java), and [FruitOrderTest.java](./src/test/java/com/lousing/poc/fruitshop/FruitOrderTest.java).

## ✅ Check your work

```bash
./mvnw test
```

### 🌐 View test results in a browser

On Linux, run the tests, generate the HTML report, and open it in your default browser:

```bash
./mvnw test surefire-report:report && xdg-open target/reports/surefire.html
```

The report is generated at `target/reports/surefire.html`. If `xdg-open` is unavailable, open that HTML file in a browser manually.

🧠 Review the concepts with the [quiz](./quiz.md).
