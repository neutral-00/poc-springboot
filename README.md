# 🍎 1.4.1 Explain and use Annotation-based Configuration - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.4.1: Explain and use Annotation-based Configuration**.

## 🛒 Fruit-shop task

The shop's `FruitOrderService` needs the `FruitPriceCatalog` bean to calculate an order total. Spring injects the catalog through the service's annotated setter.

## 📚 Just enough theory

- Spring annotations provide configuration metadata on Java classes and methods.
- `@Bean` declares a bean; `@Autowired` marks an injection point where Spring supplies another bean.
- `@Autowired` can mark constructors, fields, or methods. This exercise uses a setter method to make the injection point visible.
- Setter injection is useful for optional dependencies; constructor injection is generally preferred for required dependencies.

## ⚙️ How it works

`FruitShopConfiguration` declares the catalog and service beans using `@Bean`. `@Autowired` on `FruitOrderService.setFruitPriceCatalog` tells Spring to supply the matching `FruitPriceCatalog` bean after creating the service. The test verifies that three apples at `2.00` each have a subtotal of `6.00`.

This lesson uses setter injection to make the annotation's injection point visible. Constructor injection is generally preferred for required dependencies; the next objective covers configuration choices.

See [FruitShopConfiguration.java](./src/main/java/com/lousing/poc/fruitshop/FruitShopConfiguration.java), [FruitOrderService.java](./src/main/java/com/lousing/poc/fruitshop/FruitOrderService.java), and [FruitOrderServiceTest.java](./src/test/java/com/lousing/poc/fruitshop/FruitOrderServiceTest.java).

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
