# 🧠 Quiz: Accessing Beans in the Application Context

## ❓ Questions

1. What is the role of Spring's `ApplicationContext`?
   - A. It manages application beans and provides access to them.
   - B. It compiles Java source files.
   - C. It stores only values from `application.properties`.

   <details>
   <summary>💡 Answer</summary>

   **A** — The application context is Spring's container for application components and beans.

   </details>

2. Which call retrieves a bean when you know its type and expect only one bean of that type?
   - A. `applicationContext.getBean(FruitCatalog.class)`
   - B. `applicationContext.getBean("FruitCatalog")`
   - C. `applicationContext.findBean(FruitCatalog.class)`

   <details>
   <summary>💡 Answer</summary>

   **A** — The type-based `getBean` method returns a bean matching the requested type.

   </details>

3. What happens when a type-based lookup finds more than one bean of the requested type?
   - A. Spring picks the first bean it finds.
   - B. Spring throws `NoUniqueBeanDefinitionException`.
   - C. Spring creates another bean automatically.

   <details>
   <summary>💡 Answer</summary>

   **B** — Spring cannot choose between multiple matching beans, so it reports the ambiguity.

   </details>

4. Which call retrieves the catalog using its bean name and verifies its type?
   - A. `applicationContext.getBean("fruitCatalog", FruitCatalog.class)`
   - B. `applicationContext.getBean(FruitCatalog.class, "fruitCatalog")`
   - C. `applicationContext.getBeanByName(FruitCatalog.class)`

   <details>
   <summary>💡 Answer</summary>

   **A** — This overload looks up the bean by name and checks that it is a `FruitCatalog`.

   </details>

5. What is the default bean name for the object returned by `FruitShopConfiguration.fruitCatalog()`?
   - A. `FruitCatalog`
   - B. `fruitCatalog`
   - C. `fruitShopConfiguration`

   <details>
   <summary>💡 Answer</summary>

   **B** — By default, the `@Bean` method name is the bean name.

   </details>

6. For a dependency that is fixed in ordinary application code, what is usually preferable to calling `getBean()`?

   <details>
   <summary>💡 Answer</summary>

   Constructor injection makes the dependency explicit and is generally preferable. This lesson uses `getBean()` specifically to practice programmatic access to the application context.

   </details>
