# 🧠 Quiz: Bean Factory and Bean Post-Processors

## ❓ Questions

1. What does a `BeanFactoryPostProcessor` primarily work with?
   - A. Bean instances after initialization.
   - B. Bean definitions before regular beans are instantiated.
   - C. HTTP requests after they reach a controller.

   <details>
   <summary>💡 Answer</summary>

   **B** — It can modify bean-definition metadata before application beans are created.

   </details>

2. What does a `BeanPostProcessor` receive?
   - A. Bean instances to process before and after initialization.
   - B. Only bean-definition names.
   - C. Maven project metadata.

   <details>
   <summary>💡 Answer</summary>

   **A** — Its callbacks receive the bean object and bean name around initialization.

   </details>

3. Why should a `BeanFactoryPostProcessor` avoid calling `getBean("fruitOffer")`?
   - A. It can cause the bean to be instantiated too early, before all factory processing is complete.
   - B. Bean definitions cannot be read by processors.
   - C. `getBean` is only available in tests.

   <details>
   <summary>💡 Answer</summary>

   **A** — Retrieving regular beans during factory post-processing can interfere with the container's normal creation lifecycle.

   </details>

4. When does `BeanPostProcessor.postProcessBeforeInitialization` run relative to `InitializingBean.afterPropertiesSet()`?
   - A. After the context has been closed.
   - B. After `afterPropertiesSet()`.
   - C. Before `afterPropertiesSet()`.

   <details>
   <summary>💡 Answer</summary>

   **C** — The before-initialization callback runs before the bean's initialization callbacks.

   </details>

5. Why are the processor factory methods declared `static` in the configuration?
   - A. To let Spring register these infrastructure processors without prematurely creating the configuration instance.
   - B. So the processors can be called only once by Java.
   - C. Because `@Bean` methods must always be static.

   <details>
   <summary>💡 Answer</summary>

   **A** — Static factory methods allow these early infrastructure beans to be created without instantiating the configuration class too soon.

   </details>

6. Which processor is appropriate for changing the `fruitOffer` definition's discount before the offer is created?
   - A. `BeanPostProcessor`
   - B. `BeanFactoryPostProcessor`
   - C. `InitializingBean`

   <details>
   <summary>💡 Answer</summary>

   **B** — The factory post-processor modifies definition metadata before the bean instance is created.

   </details>
