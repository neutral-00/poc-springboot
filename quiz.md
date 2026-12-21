# 🧠 Quiz: Using the Spring Expression Language (SpEL)

## ❓ Questions

1. Which delimiters mark a SpEL expression inside `@Value`?
   - A. `#{...}`
   - B. `${...}`
   - C. `@{...}`

   <details>
   <summary>💡 Answer</summary>

   **A** — `#{...}` marks an expression to be evaluated by SpEL.

   </details>

2. What does `fruitPriceCatalog.prices['apple']` retrieve?
   - A. The active Spring profile.
   - B. The `fruitshop.apple-price` property key.
   - C. The `apple` entry from the `prices` map on the `fruitPriceCatalog` bean.

   <details>
   <summary>💡 Answer</summary>

   **C** — The expression references the bean, reads its `prices` property, and indexes the map by `apple`.

   </details>

3. Why does the SpEL expression make the test use the overridden price?
   - A. Spring skips the catalog bean in tests.
   - B. The expression reads the current price from the catalog bean.
   - C. SpEL automatically changes the test assertion.

   <details>
   <summary>💡 Answer</summary>

   **B** — The catalog receives the overridden property, and SpEL reads that value when creating the order.

   </details>

4. In the expression `fruitPriceCatalog.prices['apple']`, what is `fruitPriceCatalog`?
   - A. The name of a Spring bean.
   - B. A property placeholder.
   - C. A Java package.

   <details>
   <summary>💡 Answer</summary>

   **A** — The `@Bean` method name is the bean name that the expression references.

   </details>

5. What does `${fruitshop.apple-price}` normally resolve?
   - A. A bean method call.
   - B. A map key.
   - C. An externalized property placeholder.

   <details>
   <summary>💡 Answer</summary>

   **C** — `${...}` resolves a property value; `#{...}` evaluates a SpEL expression.

   </details>

6. What is the benefit of using SpEL in this checkout configuration?
   - A. It avoids creating the Spring application context.
   - B. It configures the order bean from a value held by another bean.
   - C. It adds a separate expression-language dependency.

   <details>
   <summary>💡 Answer</summary>

   **B** — SpEL can connect bean configuration to values exposed by another Spring bean.

   </details>
