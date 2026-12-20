# 🧠 Quiz: Handling Multiple Configuration Files

## ❓ Questions

1. Why might a Spring application use several `@Configuration` classes?
   - A. To group related bean definitions by concern.
   - B. To make Spring create a separate application context for every class.
   - C. To avoid registering beans.

   <details>
   <summary>💡 Answer</summary>

   **A** — Separating configuration by concern keeps bean definitions organized and easier to maintain.

   </details>

2. What does `@Import` do when placed on `FruitShopConfiguration`?
   - A. Adds the imported configuration classes to the application context.
   - B. Copies Java source files into the current package.
   - C. Enables component scanning for the entire classpath.

   <details>
   <summary>💡 Answer</summary>

   **A** — `@Import` registers the specified configuration classes as part of the application configuration.

   </details>

3. Why aren't `FruitCatalogConfiguration` and `FruitInventoryConfiguration` found by the default component scan?
   - A. They are outside the package of the application class and its subpackages.
   - B. `@Configuration` classes cannot be component-scanned.
   - C. They do not have `@Bean` methods.

   <details>
   <summary>💡 Answer</summary>

   **A** — `@SpringBootApplication` scans from `com.lousing.poc`; the two configuration classes are in packages outside that scan.

   </details>

4. How can one `@Import` annotation include both shop configurations?
   - A. Pass both class literals in an array.
   - B. Add two `@Import` annotations to the same class.
   - C. Pass their package names as strings.

   <details>
   <summary>💡 Answer</summary>

   **A** — Use `@Import({FruitCatalogConfiguration.class, FruitInventoryConfiguration.class})`.

   </details>

5. What would the tests report if `FruitInventoryConfiguration` were removed from the imports?

   <details>
   <summary>💡 Answer</summary>

   The inventory bean would not be registered, so looking it up by type would throw `NoSuchBeanDefinitionException`.

   </details>
