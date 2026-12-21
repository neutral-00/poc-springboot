# 🍎 1.4.3 Use @PostConstruct and @PreDestroy - Starter

## 🎯 Learning objective

Practice the Spring Certified Professional objective **1.4.3: Use @PostConstruct and @PreDestroy**.

## 🛒 Fruit-shop task

When the fruit shop starts, its inventory bean should load the available fruit list. When the application context shuts down, the bean should release its inventory resources.

## 📚 Just enough theory

- `@PostConstruct` marks a method Spring calls after dependency injection and before the bean is ready for use.
- `@PreDestroy` marks a method Spring calls when the context shuts down and the bean is being destroyed.
- These callbacks are useful for initialization and cleanup; they should not replace constructor setup or explicit resource ownership.
- This project uses Spring Framework 5.3, which uses the `javax.annotation` package for these annotations.

## 🛠️ Your task

1. Run the tests and notice that the inventory is not loaded and is not marked closed.
2. Annotate `FruitInventory.loadInventory` with `@PostConstruct`.
3. Annotate `FruitInventory.releaseInventory` with `@PreDestroy`.
4. Run the tests again and confirm that initialization happens on context startup and cleanup happens on context close.

## ✅ Check your work

```bash
./mvnw test
```

The two focused tests intentionally fail because the lifecycle methods are not yet annotated: the fruit list remains empty, and shutdown cleanup is not called.

🏁 The completed example is on `1.4.3-use-postconstruct-and-predestroy`.
