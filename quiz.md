# 🧠 Quiz: Defining Spring Beans with Java Code

## ❓ Questions

1. In Spring, what makes an object a bean?
   - A. It is created with the `new` keyword.
   - B. It is managed by the Spring application context.
   - C. It has a class name ending in `Bean`.

   <details>
   <summary>💡 Answer</summary>

   **B** — A bean is an object managed by the Spring application context.

   </details>

2. What is the role of `@Configuration` in `FruitShopConfiguration`?
   - A. It marks a class that declares Spring configuration.
   - B. It creates a new application context for every test.
   - C. It makes every method in the class an endpoint.

   <details>
   <summary>💡 Answer</summary>

   **A** — `@Configuration` marks a class that declares bean definitions and other configuration.

   </details>

3. What does the `@Bean` annotation on `fruitCatalog()` do?
   - A. Registers the returned `FruitCatalog` object as a Spring bean.
   - B. Makes `FruitCatalog` a Java language keyword.
   - C. Adds the fruit prices to application properties.

   <details>
   <summary>💡 Answer</summary>

   **A** — Spring calls the method and registers its returned object as a bean.

   </details>

4. What is the default bean name for the object returned by `fruitCatalog()`?
   - A. `FruitCatalog`
   - B. `fruitCatalog`
   - C. `fruitShopConfiguration`

   <details>
   <summary>💡 Answer</summary>

   **B** — The `@Bean` method name is the default bean name.

   </details>

5. Why is `FruitShopConfiguration` discovered without `@Import`?
   - A. It is in a subpackage of the application class, so component scanning finds it.
   - B. Spring automatically scans every package on the classpath.
   - C. The test class imports it directly.

   <details>
   <summary>💡 Answer</summary>

   **A** — The configuration is under the package scanned from the application class.

   </details>

6. On the starter branch, why does injecting `FruitCatalog` fail?
   - A. Spring cannot inject classes with a `Map` field.
   - B. The class exists, but no configuration registers it as a bean.
   - C. `@Autowired` only works with interfaces.

   <details>
   <summary>💡 Answer</summary>

   **B** — A plain Java class is not automatically a Spring bean; the starter intentionally has no bean definition for it.

   </details>

7. If the `@Bean` method is renamed to `catalog`, what is its default bean name? Would injection by type still work?

   <details>
   <summary>💡 Answer</summary>

   The default name becomes **`catalog`**. Injection by type still works because the bean's type remains `FruitCatalog` and there is only one matching bean.

   </details>
