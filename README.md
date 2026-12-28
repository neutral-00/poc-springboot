# 🍎 1.4.4 Explain and use “Stereotype” Annotations - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.4.4: Explain and use “Stereotype” Annotations**.

## 🛒 Fruit-shop task

The shop uses stereotypes to register its price repository, formatter, and business service for component scanning. The service coordinates the other beans to display a fruit's price.

## 📚 Just enough theory

- Stereotype annotations describe a class's role and let component scanning register it as a Spring bean.
- `@Component` is the general-purpose stereotype. `@Repository`, `@Service`, and `@Controller` express data-access, business, and web roles; these specialized annotations are themselves component stereotypes.
- `@SpringBootApplication` enables component scanning from its package and its subpackages.

## ⚙️ How it works

`FruitPriceRepository` uses `@Repository` for the data-access role, `FruitPriceFormatter` uses the general `@Component`, and `FruitPriceService` uses `@Service` for business logic. Because these classes are under the application's base package, Spring Boot discovers them during component scanning. The service uses constructor injection for its required dependencies.

`@Controller` is the stereotype for web presentation components. It is not needed for this focused non-web example.

See [FruitPriceRepository.java](./src/main/java/com/lousing/poc/fruitshop/FruitPriceRepository.java), [FruitPriceFormatter.java](./src/main/java/com/lousing/poc/fruitshop/FruitPriceFormatter.java), and [FruitPriceService.java](./src/main/java/com/lousing/poc/fruitshop/FruitPriceService.java).

## ✅ Check your work

```bash
./mvnw test
```

The test verifies that the scanned service combines the repository's price with the formatter's output.

### 🌐 View test results in a browser

On Linux, run the tests, generate the HTML report, and open it in your default browser:

```bash
./mvnw test surefire-report:report && xdg-open target/reports/surefire.html
```

The report is generated at `target/reports/surefire.html`. If `xdg-open` is unavailable, open that HTML file in a browser manually.

🧠 Review the concepts with the [quiz](./quiz.md).

🏁 The completed example is on `1.4.4-explain-and-use-stereotype-annotations`.
