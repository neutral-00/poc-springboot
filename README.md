# 🍎 1.2.5 Explain and define Bean Scopes - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.2.5: Explain and define Bean Scopes**.

## ⚙️ Singleton and prototype beans

Spring's default scope is **singleton**: each bean definition has one shared instance per application context. The `FruitCatalog` bean uses this default.

The `FruitOrderDraft` bean uses **prototype** scope, configured with `@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)`. Spring creates a new instance each time the context is asked for that bean, so separate shoppers' drafts don't share mutable state.

Spring also provides web-aware scopes, such as request and session, for web applications. This lesson focuses on singleton and prototype so you can observe the difference directly.

See [FruitShopConfiguration.java](./src/main/java/com/lousing/poc/fruitshop/FruitShopConfiguration.java), [FruitCatalog.java](./src/main/java/com/lousing/poc/fruitshop/FruitCatalog.java), [FruitOrderDraft.java](./src/main/java/com/lousing/poc/fruitshop/FruitOrderDraft.java), and [FruitBeanScopeTest.java](./src/test/java/com/lousing/poc/fruitshop/FruitBeanScopeTest.java).

## ✅ Verify it

```bash
./mvnw test
```

The tests confirm that repeated catalog lookups return the same instance, while separate order-draft lookups return different instances with isolated state.

### 🌐 View test results in a browser

On Linux, run the tests, generate the HTML report, and open it in your default browser:

```bash
./mvnw test surefire-report:report && xdg-open target/reports/surefire.html
```

The report is generated at `target/reports/surefire.html`. If `xdg-open` is unavailable, open that HTML file in a browser manually.

🧑‍💻 For the hands-on exercise, start from `1.2.5-explain-and-define-bean-scopes-start`.

🧠 Review the concepts with the [quiz](./quiz.md).
