# 🍎 1.3.3 Use the Spring Expression Language (SpEL) - Starter

## 🎯 Learning objective

Practice the Spring Certified Professional objective **1.3.3: Use the Spring Expression Language (SpEL)**.

## 🛒 Fruit-shop task

The shop's apple price is held in its price catalog, but the checkout order currently hardcodes the unit price. Use SpEL to read the apple price from the catalog bean when creating the order.

## 📚 Just enough theory

- SpEL evaluates expressions at runtime.
- In Spring configuration, `@Value("#{...}")` can evaluate SpEL expressions.
- An expression can reference a bean, read its properties, and access a map entry, for example `#{fruitPriceCatalog.prices['apple']}`.

## 🛠️ Your task

1. Run the tests and notice that the order ignores the test's overridden apple price.
2. Update the `fruitOrder` bean method in `FruitShopConfiguration` to receive the apple price from the `fruitPriceCatalog` bean using SpEL.
3. Use the expression result to create the `FruitOrder` instead of hardcoding the price.
4. Run the tests again and confirm that three apples at `2.00` each cost `6.00`.

## ✅ Check your work

```bash
./mvnw test
```

The focused test intentionally fails at first: the configuration uses the default price of `1.50`, ignoring the test's `2.00` override.

🏁 The completed example is on `1.3.3-use-the-spring-expression-language-spel`.
