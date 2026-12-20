# 🍎 1.2.4 Handle Dependencies between Beans - Starter

## 🎯 Learning objective

Practice the Spring Certified Professional objective **1.2.4: Handle Dependencies between Beans**.

## 🛒 Fruit-shop task

The shop's `FruitOrderService` needs the `FruitCatalog` to calculate order totals. The service constructor already requires a catalog, and the catalog is registered as a bean.

Complete the `fruitOrderService` bean method in `FruitShopConfiguration` so Spring supplies the catalog bean to the service.

## 📚 Just enough theory

- Beans can depend on other beans.
- A `@Bean` factory method can declare dependencies as method parameters. Spring resolves each parameter from the application context when it calls the method.
- This keeps the dependency explicit and avoids manually retrieving it with `ApplicationContext.getBean()`.

## 🛠️ Your task

1. Add a `FruitCatalog` parameter to the `fruitOrderService` method.
2. Pass that parameter to the `FruitOrderService` constructor and return the new service.
3. Run the test and confirm the service calculates the expected order total.

## ✅ Check your work

```bash
./mvnw test
```

The focused test intentionally fails at first because the `fruitOrderService` bean method is unfinished and throws `UnsupportedOperationException`.

🏁 The completed example is on `1.2.4-handle-dependencies-between-beans`.
