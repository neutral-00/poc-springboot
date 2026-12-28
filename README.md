# 🍎 1.5.1 Explain the Spring Bean Lifecycle - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.5.1: Explain the Spring Bean Lifecycle**.

## 🛒 Fruit-shop task

When the shop creates its inventory bean, Spring invokes several initialization callbacks before the bean is ready. When the context closes, Spring invokes its destruction callbacks. The callback journal makes their order observable.

## 📚 Just enough theory

- A bean is instantiated, dependencies are populated, and Spring runs initialization callbacks before making it available for use.
- For this bean, initialization proceeds from construction to `@PostConstruct`, `InitializingBean.afterPropertiesSet()`, and then the configured `@Bean(initMethod = ...)`.
- During context shutdown, Spring calls `@PreDestroy`, then `DisposableBean.destroy()`, followed by the configured destroy method.
- Bean post-processors also participate before and after initialization callbacks; they are covered in the next objective.

## ⚙️ How it works

`FruitInventory` records constructor, annotation, interface, and custom initialization/destruction callbacks. `FruitShopConfiguration` declares the custom callback methods through `@Bean(initMethod = ..., destroyMethod = ...)`. The tests create and close an `AnnotationConfigApplicationContext` to verify that initialization callbacks run in order and that destruction callbacks run when the context closes.

The callbacks are alternatives for specific lifecycle needs; avoid duplicating the same initialization or cleanup work across multiple hooks. The `javax.annotation-api` dependency is needed because this project uses Spring Framework 5.3.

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

🏁 The completed example is on `1.5.1-explain-the-spring-bean-lifecycle`.
