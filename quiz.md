# 🧠 Quiz: Using External Properties to Control Configuration

## ❓ Questions

1. Why store the fruit-shop discount in an external property instead of hardcoding it?
   - A. It makes the discount immutable at runtime.
   - B. It removes the need for a Spring application context.
   - C. It allows configuration to change without editing the Java code.

   <details>
   <summary>💡 Answer</summary>

   **C** — Externalized configuration separates environment-specific values from application code.

   </details>

2. Which annotation injects the configured discount property into the `@Bean` method parameter?
   - A. `@PropertySource`
   - B. `@Value`
   - C. `@ConfigurationPropertiesScan`

   <details>
   <summary>💡 Answer</summary>

   **B** — `@Value("${fruitshop.bulk-discount-percent}")` injects the property's value.

   </details>

3. If the subtotal is `100.00` and the test overrides the discount to 15%, what discounted price should the policy return?
   - A. `85.00`
   - B. `90.00`
   - C. `15.00`

   <details>
   <summary>💡 Answer</summary>

   **A** — A 15% discount removes `15.00` from the subtotal, leaving `85.00`.

   </details>

4. What value does `application.properties` provide for the discount in this lesson?
   - A. `15`
   - B. `0`
   - C. `10`

   <details>
   <summary>💡 Answer</summary>

   **C** — The file defines a default discount of 10%; the test overrides it to 15%.

   </details>

5. What does the test's `@SpringBootTest(properties = "fruitshop.bulk-discount-percent=15")` demonstrate?
   - A. Test properties can override the default from `application.properties`.
   - B. Java fields are automatically changed by JUnit.
   - C. The property is written back to `application.properties`.

   <details>
   <summary>💡 Answer</summary>

   **A** — The test supplies a higher-priority property value and checks that the bean uses it.

   </details>

6. If the property key is missing and no default is specified in `@Value`, what normally happens during context startup?
   - A. Spring silently uses zero.
   - B. The context fails because the placeholder cannot be resolved.
   - C. Spring removes the `FruitDiscountPolicy` bean.

   <details>
   <summary>💡 Answer</summary>

   **B** — An unresolved required placeholder prevents Spring from creating the bean.

   </details>
