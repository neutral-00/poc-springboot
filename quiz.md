# 🧠 Quiz: Stereotype Annotations

## ❓ Questions

1. What do stereotype annotations tell Spring?
   - A. Which Maven profile to activate.
   - B. A class's role and that it can be registered as a Spring bean.
   - C. Which method should run when a context shuts down.

   <details>
   <summary>💡 Answer</summary>

   **B** — Stereotypes identify component classes and communicate their role.

   </details>

2. Which stereotype is intended for business-logic classes?
   - A. `@Service`
   - B. `@Repository`
   - C. `@Controller`

   <details>
   <summary>💡 Answer</summary>

   **A** — `@Service` marks a class that holds business logic.

   </details>

3. Which annotation is the general-purpose stereotype?
   - A. `@Bean`
   - B. `@Configuration`
   - C. `@Component`

   <details>
   <summary>💡 Answer</summary>

   **C** — `@Component` is the generic stereotype for a Spring-managed component.

   </details>

4. What role does `@Repository` identify?
   - A. Web presentation.
   - B. Data access.
   - C. Application startup.

   <details>
   <summary>💡 Answer</summary>

   **B** — `@Repository` identifies a data-access component.

   </details>

5. From where does `@SpringBootApplication` component scanning search by default?
   - A. Every package on the machine.
   - B. Only the `java.*` packages.
   - C. Its package and descendant packages.

   <details>
   <summary>💡 Answer</summary>

   **C** — The application's package establishes the default scan base, including its subpackages.

   </details>

6. Why did the starter test fail before `FruitPriceService` had `@Service`?
   - A. The service was not discovered and therefore was not available for injection.
   - B. `@Repository` prevents other beans from being injected.
   - C. Spring cannot inject beans through constructors.

   <details>
   <summary>💡 Answer</summary>

   **A** — Without a stereotype or another bean definition, component scanning does not register the service.

   </details>
