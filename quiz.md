# 🧠 Quiz: Handling Dependencies between Beans

## ❓ Questions

1. What does it mean for `FruitOrderService` to depend on `FruitCatalog`?
   - A. The service creates a new application context.
   - B. The service needs a catalog object to perform its work.
   - C. The catalog must extend the service class.

   <details>
   <summary>💡 Answer</summary>

   **B** — `FruitOrderService` needs a `FruitCatalog` to look up fruit prices and calculate order totals.

   </details>

2. How does Spring supply the catalog to the `fruitOrderService` `@Bean` method?
   - A. Spring resolves the method parameter from a matching bean in the application context.
   - B. It reads the parameter name from `application.properties`.
   - C. The method must call `new FruitCatalog()` itself.

   <details>
   <summary>💡 Answer</summary>

   **A** — Spring resolves `FruitCatalog` by type and supplies the registered bean when invoking the factory method.

   </details>

3. What is the primary benefit of declaring a bean dependency as a factory-method parameter?
   - A. It disables dependency injection.
   - B. It creates a new instance of the dependency for every method call.
   - C. It makes the required dependency explicit and lets Spring provide it.

   <details>
   <summary>💡 Answer</summary>

   **C** — The method declares what it needs, and Spring manages providing the matching bean.

   </details>

4. What happens if there is no `FruitCatalog` bean available for the `fruitOrderService` method parameter?
   - A. Spring silently passes `null`.
   - B. Spring creates a default `FruitCatalog` automatically.
   - C. Application context creation fails because the required dependency cannot be resolved.

   <details>
   <summary>💡 Answer</summary>

   **C** — A required bean method parameter must be satisfied; otherwise Spring cannot create the dependent bean.

   </details>

5. In this example, which object should construct and provide the `FruitCatalog` dependency?
   - A. Spring, using the bean definitions in the application context
   - B. `FruitCatalog`
   - C. `FruitOrderServiceTest`

   <details>
   <summary>💡 Answer</summary>

   **A** — Spring creates the configured catalog bean and injects it when creating the order service.

   </details>
