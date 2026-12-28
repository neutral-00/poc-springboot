# 🍎 1.5.1 Explain the Spring Bean Lifecycle - Starter

## 🎯 Learning objective

Practice the Spring Certified Professional objective **1.5.1: Explain the Spring Bean Lifecycle**.

## 🛒 Fruit-shop task

When the shop creates its inventory bean, Spring invokes several initialization callbacks before the bean is ready. When the context closes, Spring invokes its destruction callbacks. Inspect the callback journal and use it to understand their order.

## 📚 Just enough theory

- A bean is instantiated, dependencies are populated, and Spring runs initialization callbacks before making it available for use.
- `@PostConstruct` runs before `InitializingBean.afterPropertiesSet()`, which runs before a configured `@Bean(initMethod = ...)`.
- During context shutdown, `@PreDestroy` runs before `DisposableBean.destroy()`, followed by a configured destroy method.
- Bean post-processors also participate around initialization; they are covered in the next objective.

## 🛠️ Your task

1. Run the tests and inspect the callback journal: the `@PostConstruct` and `@PreDestroy` entries are missing.
2. Add `@PostConstruct` to `FruitInventory.loadInventory`.
3. Add `@PreDestroy` to `FruitInventory.releaseInventory`.
4. Run the tests again and verify the expected initialization and destruction order.

## ✅ Check your work

```bash
./mvnw test
```

The focused tests intentionally fail because the annotation callbacks are not registered yet. The other lifecycle callbacks are already wired so you can compare their order.

🏁 The completed example is on `1.5.1-explain-the-spring-bean-lifecycle`.
