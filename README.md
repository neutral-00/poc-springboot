# 🍎 1.4.3 Use @PostConstruct and @PreDestroy - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.4.3: Use @PostConstruct and @PreDestroy**.

## 🛒 Fruit-shop task

When the fruit shop starts, its inventory bean loads the available fruit list. When the application context shuts down, the bean releases its inventory resources.

## 📚 Just enough theory

- `@PostConstruct` marks a method Spring calls after dependency injection and before the bean is ready for use.
- `@PreDestroy` marks a method Spring calls when the context shuts down and the bean is being destroyed.
- These callbacks are useful for initialization and cleanup; they should not replace constructor setup or explicit resource ownership.
- This project uses Spring Framework 5.3, so the callbacks come from `javax.annotation`; the API dependency is declared in [pom.xml](./pom.xml).

## ⚙️ How it works

`FruitInventory` is created and managed by Spring through `FruitShopConfiguration`. Spring invokes `loadInventory` after creating the bean because it is annotated with `@PostConstruct`. It invokes `releaseInventory` when the test closes the application context because it is annotated with `@PreDestroy`. These callbacks apply to Spring-managed beans; constructing the class directly with `new` does not trigger them.

See [FruitInventory.java](./src/main/java/com/lousing/poc/fruitshop/FruitInventory.java), [FruitShopConfiguration.java](./src/main/java/com/lousing/poc/fruitshop/FruitShopConfiguration.java), and [FruitInventoryLifecycleTest.java](./src/test/java/com/lousing/poc/fruitshop/FruitInventoryLifecycleTest.java).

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

🏁 The completed example is on `1.4.3-use-postconstruct-and-predestroy`.
