# 🧠 Quiz: Using @PostConstruct and @PreDestroy

## ❓ Questions

1. When does Spring call a method annotated with `@PostConstruct`?
   - A. Before the bean is instantiated.
   - B. Only when the application process exits.
   - C. After dependency injection, during bean initialization.

   <details>
   <summary>💡 Answer</summary>

   **C** — Spring calls it after setting up the bean's dependencies and before the bean is ready for use.

   </details>

2. When is a `@PreDestroy` method called for a singleton bean?
   - A. When the Spring context shuts down and destroys the bean.
   - B. Immediately after each method call.
   - C. Before the bean is constructed.

   <details>
   <summary>💡 Answer</summary>

   **A** — The callback runs as the Spring container shuts down and destroys its managed singleton.

   </details>

3. Why do the lifecycle tests use `AnnotationConfigApplicationContext`?
   - A. It makes the callbacks run on objects created with `new`.
   - B. It allows the test to create and explicitly close a Spring-managed context.
   - C. It replaces the need for lifecycle annotations.

   <details>
   <summary>💡 Answer</summary>

   **B** — Closing the context gives the test a clear point at which to verify `@PreDestroy`.

   </details>

4. Which annotation API package is used by this Spring Framework 5.3 project?
   - A. `jakarta.annotation` only.
   - B. `org.springframework.annotation`.
   - C. `javax.annotation`.

   <details>
   <summary>💡 Answer</summary>

   **C** — Spring Framework 5.3 uses the JSR-250 annotations from `javax.annotation`.

   </details>

5. What happens if a `FruitInventory` is created directly with `new` instead of by Spring?
   - A. Spring invokes both callbacks when the object is garbage-collected.
   - B. The lifecycle annotations are not processed by Spring.
   - C. The callbacks run only if the class has a `@Bean` method.

   <details>
   <summary>💡 Answer</summary>

   **B** — The callbacks are managed by Spring and do not run on unmanaged objects.

   </details>

6. Which callback is the right place to release an external resource owned by a bean?
   - A. `@PreDestroy`
   - B. `@PostConstruct`
   - C. `@Autowired`

   <details>
   <summary>💡 Answer</summary>

   **A** — `@PreDestroy` is intended for cleanup before a managed bean is destroyed.

   </details>
