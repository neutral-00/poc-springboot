# 🧠 Quiz: Annotation-based Configuration

## ❓ Questions

1. What does annotation-based configuration provide to the Spring container?
   - A. A replacement for the application context.
   - B. Configuration metadata on Java classes and methods.
   - C. A way to avoid creating beans.

   <details>
   <summary>💡 Answer</summary>

   **B** — Spring processes annotations on Java declarations as configuration metadata.

   </details>

2. In this lesson, what does `@Bean` do?
   - A. Declares a method whose returned object is registered as a Spring bean.
   - B. Injects a dependency into a setter.
   - C. Activates component scanning on a test.

   <details>
   <summary>💡 Answer</summary>

   **A** — The `@Bean` methods in the configuration class declare the catalog and service beans.

   </details>

3. What does `@Autowired` on `setFruitPriceCatalog` tell Spring to do?
   - A. Invoke the setter before constructing the service.
   - B. Turn the setter into a bean definition.
   - C. Inject a matching bean through the setter.

   <details>
   <summary>💡 Answer</summary>

   **C** — Spring supplies the matching `FruitPriceCatalog` bean at this annotated injection point.

   </details>

4. When does Spring perform this setter injection?
   - A. After creating the service bean, during dependency injection.
   - B. Only when the service method is called.
   - C. Before loading the configuration class.

   <details>
   <summary>💡 Answer</summary>

   **A** — Spring creates the bean, then processes its autowired injection points.

   </details>

5. Why does the starter test fail before the annotation is added?
   - A. The catalog bean is not declared.
   - B. Spring does not treat the unannotated setter as an injection point.
   - C. `@Bean` methods cannot create service objects.

   <details>
   <summary>💡 Answer</summary>

   **B** — Without `@Autowired`, Spring does not call this setter to inject the catalog.

   </details>

6. Which style is generally preferred for a required dependency in production code?
   - A. Field injection.
   - B. Setter injection with no annotation.
   - C. Constructor injection.

   <details>
   <summary>💡 Answer</summary>

   **C** — Constructor injection makes required dependencies explicit and supports immutable fields.

   </details>
