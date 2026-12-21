# 🍎 1.4.2 Discuss Best Practices for Configuration choices - Starter

## 🎯 Learning objective

Practice the Spring Certified Professional objective **1.4.2: Discuss Best Practices for Configuration choices**.

## 🛒 Fruit-shop task

The shop is integrating a vendor-provided fruit-label printer. The service is already configured, but Spring has no bean definition for the printer library class. Since the shop does not own that class, register it through Java configuration rather than modifying the library.

## 📚 Just enough theory

- Choose a configuration style based on who owns the class and how it should be wired.
- Java configuration with `@Bean` is a good fit for third-party classes that cannot be annotated.
- For application-owned components, stereotype annotations and component scanning can reduce explicit bean declarations; that is covered in a later objective.
- Keep configuration explicit and avoid mixing configuration styles without a clear reason.

## 🛠️ Your task

1. Run the tests and notice that Spring cannot create `FruitLabelService` because no `FruitLabelPrinter` bean exists.
2. Add a `@Bean` method for `FruitLabelPrinter` in `FruitShopConfiguration`.
3. Leave the vendor printer class unchanged.
4. Run the tests again and confirm that the service creates the label `Fresh Apple`.

## ✅ Check your work

```bash
./mvnw test
```

The Spring context tests intentionally fail at startup because `FruitShopConfiguration` declares a service that requires the vendor printer, but does not yet register the printer as a bean. Adding the missing `@Bean` declaration resolves that dependency.

🏁 The completed example is on `1.4.2-discuss-best-practices-for-configuration-choices`.
