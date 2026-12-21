# 🍎 1.3.1 Use External Properties to control Configuration - Starter

## 🎯 Learning objective

Practice the Spring Certified Professional objective **1.3.1: Use External Properties to control Configuration**.

## 🛒 Fruit-shop task

The shop wants to change its bulk discount without changing Java code. The discount percentage is in `application.properties`, but `FruitShopConfiguration` currently hardcodes the value when creating `FruitDiscountPolicy`.

Update the bean configuration to use the property instead.

## 📚 Just enough theory

- Externalized configuration keeps environment-specific values out of application code.
- Spring Boot loads `application.properties` and makes its values available to the application context.
- `@Value("${property.name}")` injects a configured property into a bean factory method parameter.
- Test properties can override the default value, letting us verify that configuration controls behavior.

## 🛠️ Your task

1. In `FruitShopConfiguration`, add a `BigDecimal` parameter to the `fruitDiscountPolicy` bean method.
2. Annotate the parameter with `@Value("${fruitshop.bulk-discount-percent}")`.
3. Use the injected value to create `FruitDiscountPolicy` instead of hardcoding `10`.
4. Run the test and confirm the test's 15% override produces a discounted total of `85.00`.

## ✅ Check your work

```bash
./mvnw test
```

The focused test intentionally fails at first: the configuration has the default 10% hardcoded, so it ignores the test's 15% property override.

🏁 The completed example is on `1.3.1-use-external-properties-to-control-configuration`.
