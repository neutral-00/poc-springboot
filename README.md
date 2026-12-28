# 🍎 1.4.4 Explain and use “Stereotype” Annotations - Starter

## 🎯 Learning objective

Practice the Spring Certified Professional objective **1.4.4: Explain and use “Stereotype” Annotations**.

## 🛒 Fruit-shop task

The shop has a price repository and a formatter, but Spring does not yet discover the business service that coordinates them. Mark the service with the appropriate stereotype so the shop can display a fruit's price.

## 📚 Just enough theory

- Stereotype annotations describe a class's role and let component scanning register it as a Spring bean.
- `@Component` is the general-purpose stereotype. `@Repository`, `@Service`, and `@Controller` express data-access, business, and web roles; these specialized annotations are themselves component stereotypes.
- `@SpringBootApplication` enables component scanning from its package and its subpackages.

## 🛠️ Your task

1. Run the tests and notice that Spring cannot inject `FruitPriceService`.
2. Add the `@Service` stereotype to `FruitPriceService`.
3. Run the tests again and confirm that the service displays `Apple: 2.00`.

## ✅ Check your work

```bash
./mvnw test
```

The focused test intentionally fails because `FruitPriceService` is not yet a component-scanned bean. The repository and formatter are already registered through their stereotypes.

🏁 The completed example is on `1.4.4-explain-and-use-stereotype-annotations`.
