# 🍎 1.2.1 Define Spring Beans using Java code - Starter

## 🎯 Learning objective

This exercise follows the Spring Certified Professional objective **1.2.1: Define Spring Beans using Java code**.

## 🛒 Fruit-shop task

The shop needs a catalog that knows each fruit's price per kilogram. The `FruitCatalog` class and a test are provided, but Spring does not manage the catalog yet.

## 📚 Just enough theory

- A Spring bean is an object created and managed by Spring.
- `@Configuration` marks a Java configuration class. A method marked `@Bean` returns an object for Spring to manage.
- By default, the `@Bean` method name is the bean name.

## 🛠️ Your task

1. Create `FruitShopConfiguration` in `com.lousing.poc.fruitshop`.
2. Mark it with `@Configuration`.
3. Add a `@Bean` method named `fruitCatalog` that returns a `FruitCatalog`.
4. Configure at least these prices: apple `2.50` and banana `1.20`.
5. Run the test and confirm it passes.

The configuration package is under the application's root package, so Spring Boot's component scan will find it; no `@Import` is needed.

## ✅ Check your work

```bash
./mvnw test
```

⚠️ The provided `FruitCatalogBeanTest` intentionally fails at first because no `FruitCatalog` bean exists. It should pass after you add the Java configuration.

🏁 The completed example is on `1.2.1-define-beans-using-java-code`.
