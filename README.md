# 🍎 1.2.5 Explain and define Bean Scopes - Starter

## 🎯 Learning objective

Practice the Spring Certified Professional objective **1.2.5: Explain and define Bean Scopes**.

## 🛒 Fruit-shop task

The shop shares its `FruitCatalog` across the application, but each customer should get an independent `FruitOrderDraft`.

The catalog already uses Spring's default singleton scope. Complete the `fruitOrderDraft` bean definition so each lookup gets a fresh draft.

## 📚 Just enough theory

- **Singleton** is the default scope: one bean instance is shared within a Spring application context.
- **Prototype** creates a new bean instance each time the context is asked for that bean.
- `@Scope` sets the scope of a bean definition. Spring injects the scope-specific instance when the bean is requested.

## 🛠️ Your task

1. Configure the `fruitOrderDraft` bean in `FruitShopConfiguration` with prototype scope.
2. Use Spring's `ConfigurableBeanFactory.SCOPE_PROTOTYPE` constant for the scope value.
3. Run the tests and confirm that catalog lookups return the same instance while each order-draft lookup returns an independent instance.

## ✅ Check your work

```bash
./mvnw test
```

The singleton test passes initially. The prototype test intentionally fails because `fruitOrderDraft` currently has the default singleton scope; it passes after you configure prototype scope.

🏁 The completed example is on `1.2.5-explain-and-define-bean-scopes`.
