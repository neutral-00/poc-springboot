# 🍎 1.4.2 Discuss Best Practices for Configuration choices - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.4.2: Discuss Best Practices for Configuration choices**.

## 🛒 Fruit-shop task

The shop integrates a vendor-provided fruit-label printer. Since the shop does not own the printer class, it registers the library object through Java configuration rather than modifying the library.

## 📚 Just enough theory

- Choose a configuration style based on who owns the class and how it should be wired.
- Java configuration with `@Bean` is a good fit for third-party classes that cannot be annotated.
- For application-owned components, stereotype annotations and component scanning can reduce explicit bean declarations; that is covered in a later objective.
- Keep configuration explicit and avoid mixing configuration styles without a clear reason.

## ⚙️ How it works

`FruitShopConfiguration` declares a `FruitLabelPrinter` bean with `@Bean`, then supplies it to the `FruitLabelService` factory method. This keeps Spring-specific wiring outside the vendor class and makes the integration explicit and easy to test.

Use component scanning and stereotype annotations for application-owned components when that reduces unnecessary bean declarations; see the later stereotype-annotations objective. Keep configuration focused, and avoid mixing XML and Java/annotation configuration without a specific migration or integration need.

See [FruitShopConfiguration.java](./src/main/java/com/lousing/poc/fruitshop/FruitShopConfiguration.java), [FruitLabelService.java](./src/main/java/com/lousing/poc/fruitshop/FruitLabelService.java), and [FruitLabelPrinter.java](./src/main/java/com/lousing/poc/vendor/FruitLabelPrinter.java).

## ✅ Check your work

```bash
./mvnw test
```

The test verifies that the configured service can use the vendor printer to create the label `Fresh Apple`.

### 🌐 View test results in a browser

On Linux, run the tests, generate the HTML report, and open it in your default browser:

```bash
./mvnw test surefire-report:report && xdg-open target/reports/surefire.html
```

The report is generated at `target/reports/surefire.html`. If `xdg-open` is unavailable, open that HTML file in a browser manually.

🧠 Review the concepts with the [quiz](./quiz.md).

🏁 The completed example is on `1.4.2-discuss-best-practices-for-configuration-choices`.
