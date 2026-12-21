# 🍎 1.3.2 Demonstrate the purpose of Profiles - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.3.2: Demonstrate the purpose of Profiles**.

## 🛒 Fruit-shop task

The fruit shop normally gives a 10% bulk discount, but offers a 15% discount during its summer promotion. The `summer` profile selects the seasonal discount without changing the Java code.

## 📚 Just enough theory

- Spring profiles let an application select configuration for a particular environment or operating mode.
- Spring Boot loads `application-{profile}.properties` when that profile is active, allowing profile-specific values to override defaults from `application.properties`.
- `@ActiveProfiles("summer")` activates the profile for the test. A deployment can activate it with `spring.profiles.active` or `SPRING_PROFILES_ACTIVE`.

## ⚙️ How it works

The default 10% discount is in [application.properties](./src/main/resources/application.properties), and [application-summer.properties](./src/main/resources/application-summer.properties) overrides it to 15% when `summer` is active. `FruitShopConfiguration` uses the selected property to create the policy. The tests verify that the default profile discounts `100.00` to `90.00` and the summer profile discounts it to `85.00`.

See [FruitShopConfiguration.java](./src/main/java/com/lousing/poc/fruitshop/FruitShopConfiguration.java), [DefaultFruitDiscountPolicyTest.java](./src/test/java/com/lousing/poc/fruitshop/DefaultFruitDiscountPolicyTest.java), and [SummerFruitDiscountPolicyTest.java](./src/test/java/com/lousing/poc/fruitshop/SummerFruitDiscountPolicyTest.java).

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
