# 🍎 1.4.1 Explain and use Annotation-based Configuration - Starter

## 🎯 Learning objective

Practice the Spring Certified Professional objective **1.4.1: Explain and use Annotation-based Configuration**.

## 🛒 Fruit-shop task

The shop's `FruitOrderService` needs the `FruitPriceCatalog` bean to calculate an order total. Spring creates both beans, but the service's setter is not yet marked for annotation-based dependency injection.

## 📚 Just enough theory

- Spring annotations provide configuration metadata on Java classes and methods.
- `@Bean` declares a bean; `@Autowired` marks an injection point where Spring supplies another bean.
- `@Autowired` can mark constructors, fields, or methods. This exercise uses a setter method to make the injection point visible.
- Setter injection is useful for optional dependencies; constructor injection is generally preferred for required dependencies.

## 🛠️ Your task

1. Run the tests and notice that the order service has no injected price catalog.
2. Add `@Autowired` to `FruitOrderService.setFruitPriceCatalog`.
3. Run the tests again and confirm that three apples at `2.00` each have a subtotal of `6.00`.

## ✅ Check your work

```bash
./mvnw test
```

The focused test intentionally errors at first because the setter is not marked for injection, leaving the catalog unset. The unfinished annotation is the cause of the failure.

🏁 The completed example is on `1.4.1-explain-and-use-annotation-based-configuration`.
