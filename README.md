# 🍎 1.2.4 Handle Dependencies between Beans - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.2.4: Handle Dependencies between Beans**.

## ⚙️ Injecting the catalog into the order service

`FruitOrderService` requires a `FruitCatalog` to calculate an order's total. The `fruitOrderService` method in `FruitShopConfiguration` declares `FruitCatalog` as a parameter. When Spring calls this `@Bean` method, it resolves the parameter from the application context and passes the bean into the service constructor.

This is dependency injection: the service declares what it needs, while Spring supplies the dependency. The configuration does not manually call `new FruitCatalog(...)` for the service or retrieve it with `ApplicationContext.getBean()`.

See [FruitShopConfiguration.java](./src/main/java/com/lousing/poc/fruitshop/FruitShopConfiguration.java), [FruitOrderService.java](./src/main/java/com/lousing/poc/fruitshop/FruitOrderService.java), and [FruitOrderServiceTest.java](./src/test/java/com/lousing/poc/fruitshop/FruitOrderServiceTest.java).

## ✅ Verify it

```bash
./mvnw test
```

The test loads the application context and verifies the order service uses the catalog bean to calculate the total for three kilograms of apples.

### 🌐 View test results in a browser

On Linux, run the tests, generate the HTML report, and open it in your default browser:

```bash
./mvnw test surefire-report:report && xdg-open target/reports/surefire.html
```

The report is generated at `target/reports/surefire.html`. If `xdg-open` is unavailable, open that HTML file in a browser manually.

🧑‍💻 For the hands-on exercise, start from `1.2.4-handle-dependencies-between-beans-start`.

🧠 Review the concepts with the [quiz](./quiz.md).
