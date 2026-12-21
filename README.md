# 🍎 1.3.1 Use External Properties to control Configuration - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.3.1: Use External Properties to control Configuration**.

## ⚙️ Configure the fruit-shop discount externally

The default bulk discount is set by `fruitshop.bulk-discount-percent` in `application.properties`. `FruitShopConfiguration` injects this value into the `FruitDiscountPolicy` bean method using `@Value`, so the discount is not hardcoded in Java.

Spring Boot externalized configuration allows values to be supplied from different sources. The test overrides the property with `@SpringBootTest(properties = ...)` to prove that the configured value controls the bean's behavior.

See [application.properties](./src/main/resources/application.properties), [FruitShopConfiguration.java](./src/main/java/com/lousing/poc/fruitshop/FruitShopConfiguration.java), and [FruitDiscountPolicyTest.java](./src/test/java/com/lousing/poc/fruitshop/FruitDiscountPolicyTest.java).

## ✅ Verify it

```bash
./mvnw test
```

The test sets a 15% override and verifies that a `100.00` subtotal is discounted to `85.00`.

### 🌐 View test results in a browser

On Linux, run the tests, generate the HTML report, and open it in your default browser:

```bash
./mvnw test surefire-report:report && xdg-open target/reports/surefire.html
```

The report is generated at `target/reports/surefire.html`. If `xdg-open` is unavailable, open that HTML file in a browser manually.

🧑‍💻 For the hands-on exercise, start from `1.3.1-use-external-properties-to-control-configuration-start`.

🧠 Review the concepts with the [quiz](./quiz.md).
