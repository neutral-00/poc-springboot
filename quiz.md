# 🧠 Quiz: The Spring Bean Lifecycle

## ❓ Questions

1. What happens before a Spring bean's initialization callbacks?
   - A. The context is destroyed.
   - B. The bean is instantiated and its dependencies are populated.
   - C. `DisposableBean.destroy()` is called.

   <details>
   <summary>💡 Answer</summary>

   **B** — Spring constructs the bean and populates its dependencies before initialization callbacks.

   </details>

2. In this example, which initialization callback runs first after construction?
   - A. The configured custom init method.
   - B. `InitializingBean.afterPropertiesSet()`.
   - C. `@PostConstruct`.

   <details>
   <summary>💡 Answer</summary>

   **C** — The annotated initialization callback runs before `afterPropertiesSet()` and the configured init method.

   </details>

3. What does `@Bean(initMethod = "initializeInventory")` configure?
   - A. A method Spring invokes after the standard initialization callbacks.
   - B. A method Spring invokes before constructing the bean.
   - C. A method Spring invokes on every bean lookup.

   <details>
   <summary>💡 Answer</summary>

   **A** — The configured init method runs after `@PostConstruct` and `afterPropertiesSet()`.

   </details>

4. When does Spring invoke destruction callbacks for a singleton bean?
   - A. Immediately after initialization.
   - B. When the application context closes.
   - C. Before creating the bean.

   <details>
   <summary>💡 Answer</summary>

   **B** — Spring invokes destruction callbacks when the context shuts down and destroys managed singletons.

   </details>

5. In this example, what is the destruction callback order?
   - A. Custom destroy method, `DisposableBean.destroy()`, then `@PreDestroy`.
   - B. `DisposableBean.destroy()`, `@PreDestroy`, then custom destroy method.
   - C. `@PreDestroy`, `DisposableBean.destroy()`, then custom destroy method.

   <details>
   <summary>💡 Answer</summary>

   **C** — The annotation callback runs first, followed by the interface callback and configured destroy method.

   </details>

6. What role do bean post-processors have in the lifecycle?
   - A. They can process beans before and after initialization callbacks.
   - B. They replace bean instantiation.
   - C. They only run when a bean is destroyed.

   <details>
   <summary>💡 Answer</summary>

   **A** — Bean post-processors can modify or wrap beans around the initialization phase.

   </details>
