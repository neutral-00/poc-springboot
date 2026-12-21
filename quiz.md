# 🧠 Quiz: Best Practices for Configuration Choices

## ❓ Questions

1. What is a good way to register a class from a third-party library as a Spring bean?
   - A. Declare a `@Bean` factory method in a configuration class.
   - B. Add `@Component` to the vendor source.
   - C. Copy the library class into the application package.

   <details>
   <summary>💡 Answer</summary>

   **A** — A Java configuration class can expose an object as a Spring bean without changing the library.

   </details>

2. Why is `FruitLabelPrinter` registered with `@Bean` in this lesson?
   - A. Spring can only manage classes that contain annotations.
   - B. The vendor class must be instantiated by the test.
   - C. The application does not own the vendor class and should keep integration wiring outside it.

   <details>
   <summary>💡 Answer</summary>

   **C** — Java configuration is suitable for classes that cannot or should not be modified to add Spring annotations.

   </details>

3. What does the `FruitLabelService` bean method parameter demonstrate?
   - A. A bean factory method can receive another bean as a dependency.
   - B. Spring automatically scans all vendor packages.
   - C. XML configuration is required for library classes.

   <details>
   <summary>💡 Answer</summary>

   **A** — Spring resolves the parameter from the application context and supplies the printer bean.

   </details>

4. When is component scanning with stereotypes a reasonable choice?
   - A. To edit classes in a third-party library.
   - B. For application-owned components when it reduces repetitive bean declarations.
   - C. Whenever an application already has Java configuration.

   <details>
   <summary>💡 Answer</summary>

   **B** — Scanning is convenient for app-owned components, while external types can be configured explicitly.

   </details>

5. Why avoid mixing XML and annotation/Java configuration without a clear need?
   - A. Spring cannot load more than one configuration style.
   - B. XML cannot define beans.
   - C. Unnecessary mixing spreads configuration and makes it harder to understand and maintain.

   <details>
   <summary>💡 Answer</summary>

   **C** — A consistent, focused configuration is easier to navigate and maintain.

   </details>

6. Must the class returned from a `@Bean` method itself have a Spring annotation?
   - A. Yes, every bean must use `@Component`.
   - B. No, the `@Bean` method registers the returned object.
   - C. Yes, unless it comes from XML.

   <details>
   <summary>💡 Answer</summary>

   **B** — `@Bean` registers the method's return value regardless of annotations on that class.

   </details>
