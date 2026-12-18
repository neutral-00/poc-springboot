# 🍎 1.2.1 Define Spring Beans using Java code - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.2.1: Define Spring Beans using Java code** with the fruit-shop catalog.

## ⚙️ What makes the catalog a Spring bean?

`FruitShopConfiguration` is annotated with `@Configuration`, so Spring Boot discovers it through component scanning. Its `fruitCatalog()` method is annotated with `@Bean`; Spring calls it and registers the returned `FruitCatalog` in the application context. The method name, `fruitCatalog`, is the default bean name.

The configuration is in a subpackage of the application class, so it is found automatically without `@Import`.

See [FruitShopConfiguration.java](./src/main/java/com/lousing/poc/fruitshop/FruitShopConfiguration.java) and [FruitCatalog.java](./src/main/java/com/lousing/poc/fruitshop/FruitCatalog.java).

## ✅ Verify it

`FruitCatalogBeanTest` loads the Spring application context, injects the catalog bean, and checks the configured apple and banana prices.

```bash
./mvnw test
```

### 🌐 View test results in a browser

On Linux, run the tests, generate the HTML report, and open it in your default browser:

```bash
./mvnw test surefire-report:report && xdg-open target/reports/surefire.html
```

The report is generated at `target/reports/surefire.html`. If `xdg-open` is unavailable, open that HTML file in a browser manually.

🧑‍💻 For the hands-on exercise, start from `1.2.1-define-beans-using-java-code-start` and add the configuration yourself.

🧠 Review the concepts with the [quiz](./quiz.md).
