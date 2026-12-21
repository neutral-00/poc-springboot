# 🧠 Quiz: Demonstrating the Purpose of Profiles

## ❓ Questions

1. What is the main purpose of Spring profiles?
   - A. To compile a separate application binary for each environment.
   - B. To select environment- or mode-specific configuration without changing application code.
   - C. To disable externalized configuration.

   <details>
   <summary>💡 Answer</summary>

   **B** — Profiles let an application select configuration suited to an environment or operating mode.

   </details>

2. Which file supplies the summer discount when the `summer` profile is active?
   - A. `summer-application.properties`
   - B. `application.properties`
   - C. `application-summer.properties`

   <details>
   <summary>💡 Answer</summary>

   **C** — Spring Boot loads `application-summer.properties` for the active `summer` profile.

   </details>

3. Which annotation activates `summer` for a Spring test?
   - A. `@ActiveProfiles("summer")`
   - B. `@Profile("summer")`
   - C. `@SpringBootConfiguration("summer")`

   <details>
   <summary>💡 Answer</summary>

   **A** — `@ActiveProfiles` selects the active profile in the test context.

   </details>

4. If no profile is explicitly active, which properties file provides the default discount?
   - A. `application-default.properties`
   - B. `application.properties`
   - C. `default.properties`

   <details>
   <summary>💡 Answer</summary>

   **B** — `application.properties` supplies the common default configuration.

   </details>

5. How can a deployment activate the `summer` profile through an environment variable?
   - A. `SPRING_PROFILE=summer`
   - B. `ACTIVE_PROFILE=summer`
   - C. `SPRING_PROFILES_ACTIVE=summer`

   <details>
   <summary>💡 Answer</summary>

   **C** — Spring Boot recognizes `SPRING_PROFILES_ACTIVE` as the environment-variable form of `spring.profiles.active`.

   </details>

6. With the `summer` profile active, what happens to `fruitshop.bulk-discount-percent`?
   - A. The profile-specific value of 15 overrides the default value of 10.
   - B. The two values are added together.
   - C. The property is ignored unless declared in Java.

   <details>
   <summary>💡 Answer</summary>

   **A** — The active profile's property source overrides the default property with the same key.

   </details>
