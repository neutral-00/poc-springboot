# 🧠 Quiz: Explaining and Defining Bean Scopes

## ❓ Questions

1. What does Spring's singleton scope mean?
   - A. Spring creates a new instance for every lookup.
   - B. One instance is shared globally across all application contexts and JVMs.
   - C. One instance is shared for that bean definition within an application context.

   <details>
   <summary>💡 Answer</summary>

   **C** — Singleton means one instance per bean definition per Spring application context.

   </details>

2. Which scope does Spring use for a bean when no scope is specified?
   - A. Singleton
   - B. Request
   - C. Prototype

   <details>
   <summary>💡 Answer</summary>

   **A** — Singleton is the default Spring bean scope.

   </details>

3. What happens when a prototype-scoped bean is requested from the application context multiple times?
   - A. Spring returns the same instance each time.
   - B. Each request creates a new instance.
   - C. Spring creates one instance per application context.

   <details>
   <summary>💡 Answer</summary>

   **B** — Prototype scope creates a fresh instance for each request to the container.

   </details>

4. Why do the two `FruitOrderDraft` instances have independent apple quantities?
   - A. The draft's state is stored in the application context.
   - B. Prototype scope gives each lookup a separate object.
   - C. `@Bean` makes every Java object immutable.

   <details>
   <summary>💡 Answer</summary>

   **B** — Each prototype lookup returns a separate instance, so changes to one draft don't affect another.

   </details>

5. Which annotation is used to configure the prototype scope on a `@Bean` method?
   - A. `@Singleton`
   - B. `@Prototype`
   - C. `@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)`

   <details>
   <summary>💡 Answer</summary>

   **C** — `@Scope` sets the bean's scope; Spring's constant avoids typing the scope name directly.

   </details>

6. Which scope is designed to associate a bean instance with an individual web request?
   - A. Request
   - B. Singleton
   - C. Prototype

   <details>
   <summary>💡 Answer</summary>

   **A** — Request scope associates a bean instance with the current HTTP request.

   </details>
