# poc-springboot

This repository is a bare-bone Spring Boot project for practicing the concepts covered by the Spring Certified Professional exam. The `main` branch holds the base project; concepts are demonstrated in separate branches named to align with the exam objectives below.

## Official Spring Boot resources

- [Spring Boot project](https://spring.io/projects/spring-boot) — official project page, documentation, features, and release links.
- [Spring Initializr](https://start.spring.io/) — generate a Spring Boot project.
- [Spring Guides](https://spring.io/guides) — official hands-on tutorials.

## Exam information

As of December 18, 2026, Broadcom's exam listing identifies the certification as **Spring Certified Professional 2024** and the exam as **Spring Professional Develop (2V0-72.22)**. The listing gives the format as 60 questions, 130 minutes, a scaled passing score of 300, and a price of $250 USD.

The official exam page still links the guide below, which was last updated January 26, 2024. Its objectives match the syllabus in this README, but its reference versions are Spring Framework 5.3, Spring Boot 2.5, and Spring Data 2021.0. I did not find a newer official exam guide. Check Broadcom's exam page before booking in case the exam or syllabus has since changed.

### Project version alignment

The exam guide does not specify a Java version. This project targets Java 17, which is supported by Spring Boot 2.5.15. The Spring Boot parent manages Spring Framework 5.3.27 and Spring Data 2021.0.12, matching the version families referenced by the guide. Keep the base project minimal; add feature-specific dependencies in the branches that practice those topics.

These legacy versions are selected for exam practice, not production deployments.

### Run locally

Use JDK 17, then run the application with `./mvnw spring-boot:run` or its tests with `./mvnw test`. The bare project has no controller yet, so requesting `/` returns 404 even when the server is running.

### Java formatting

The project uses the Eclipse JDT profile in `eclipse-formatter.xml` for consistent Java formatting. VS Code's Java extension can use this file through `java.format.settings.url` and `java.format.settings.profile` (`Fruit Shop`); enable Java format-on-save in editor settings. In IntelliJ IDEA, install the Eclipse Code Formatter plugin and select this profile. In LazyVim, configure `nvim-jdtls` with `settings.java.format.settings.url` pointing to `eclipse-formatter.xml` and `settings.java.format.settings.profile` set to `Fruit Shop`. If the editor uses a different formatter, it may produce different results; Spotless is the project's formatting check.

Run `./mvnw spotless:apply` to format Java sources, or `./mvnw spotless:check` to check them. The check is also run by `./mvnw verify`.

### Official exam and purchase links

- [Broadcom exam details and registration](https://www.broadcom.com/support/education/software/certification/exams/spring-pro-develop-exam)
- [Official exam guide (PDF)](https://docs.broadcom.com/docs/vmw-spring-professional-develop-exam-guide)
- [Purchase an exam voucher](https://us.vmwarecertificationmarketplace.com/exam-vouchers/c/1200070) — Broadcom links to this US marketplace from the exam page; it currently lists a digital exam voucher for $250 USD. I could not verify an India-specific storefront, INR price, or India redemption from the public official pages. Confirm voucher eligibility, country, taxes, and final price with Broadcom before paying.
- [Voucher terms](https://us.vmwarecertificationmarketplace.com/voucher-terms) — voucher sales are final and the voucher expires on the date sent with its number.
- [Pearson VUE Broadcom program](https://www.pearsonvue.com/us/en/broadcom.html) — use “Find a test center” to check availability in India, or sign in to schedule.
- [Pearson VUE online testing (OnVUE)](https://www.pearsonvue.com/us/en/broadcom/onvue.html) — check system and location eligibility before booking online.
- [Spring Certified Professional learning path](https://spring.academy/learning-path)

The exam page directs candidates to sign in to [Broadcom CertMetrics](https://cp.certmetrics.com/vmware/en/login) to register and schedule through Pearson VUE. For India-specific voucher or exam questions, contact Broadcom at [global.exams@broadcom.com](mailto:global.exams@broadcom.com) before purchasing.

## Exam syllabus

The section, objective, and sub-objective names below follow the official exam guide.

### Section 1 – Spring Core

#### Objective 1.1 – Introduction to Spring Framework

#### Objective 1.2 – Java Configuration

- **1.2.1** Define Spring Beans using Java code
- **1.2.2** Access Beans in the Application Context
- **1.2.3** Handle multiple Configuration files
- **1.2.4** Handle Dependencies between Beans
- **1.2.5** Explain and define Bean Scopes

#### Objective 1.3 – Properties and Profiles

- **1.3.1** Use External Properties to control Configuration
- **1.3.2** Demonstrate the purpose of Profiles
- **1.3.3** Use the Spring Expression Language (SpEL)

#### Objective 1.4 – Annotation-Based Configuration and Component Scanning

- **1.4.1** Explain and use Annotation-based Configuration
- **1.4.2** Discuss Best Practices for Configuration choices
- **1.4.3** Use @PostConstruct and @PreDestroy
- **1.4.4** Explain and use “Stereotype” Annotations

#### Objective 1.5 – Spring Bean Lifecycle

- **1.5.1** Explain the Spring Bean Lifecycle
- **1.5.2** Use a BeanFactoryPostProcessor and a BeanPostProcessor
- **1.5.3** Explain how Spring proxies add behavior at runtime
- **1.5.4** Describe how Spring determines bean creation order
- **1.5.5** Avoid issues when Injecting beans by type

#### Objective 1.6 – Aspect Oriented Programming

- **1.6.1** Explain the concepts behind AOP and the problems that it solves
- **1.6.2** Implement and deploy Advices using Spring AOP
- **1.6.3** Use AOP Pointcut Expressions
- **1.6.4** Explain different types of Advice and when to use them

### Section 2 – Data Management

#### Objective 2.1 – Introduction to Spring JDBC

- **2.1.1** Use and configure Spring’s JdbcTemplate
- **2.1.2** Execute queries using callbacks to handle result sets
- **2.1.3** Handle data access exceptions

#### Objective 2.2 – Transaction Management with Spring

- **2.2.1** Describe and use Spring Transaction Management
- **2.2.2** Configure Transaction Propagation
- **2.2.3** Setup Rollback rules
- **2.2.4** Use Transactions in Tests

#### Objective 2.3 – Spring Boot and Spring Data for Backing Stores

- **2.3.1** Implement a Spring JPA application using Spring Boot
- **2.3.2** Create Spring Data Repositories for JPA

### Section 3 – Spring MVC

#### Objective 3.1 – Web Applications with Spring Boot

- **3.1.1** Explain how to create a Spring MVC application using Spring Boot
- **3.1.2** Describe the basic request processing lifecycle for REST requests
- **3.1.3** Create a simple RESTful controller to handle GET requests
- **3.1.4** Configure for deployment

#### Objective 3.2 – REST Applications

- **3.2.1** Create controllers to support the REST endpoints for various verbs
- **3.2.2** Utilize RestTemplate to invoke RESTful services

### Section 4 – Testing

#### Objective 4.1 – Testing Spring Applications

- **4.1.1** Write tests using JUnit 5
- **4.1.2** Write Integration Tests using Spring
- **4.1.3** Configure Tests using Spring Profiles
- **4.1.4** Extend Spring Tests to work with Databases

#### Objective 4.2 – Advanced Testing with Spring Boot and MockMVC

- **4.2.1** Enable Spring Boot testing
- **4.2.2** Perform integration testing
- **4.2.3** Perform MockMVC testing
- **4.2.4** Perform slice testing

### Section 5 – Security

#### Objective 5.1 – Explain basic security concepts

#### Objective 5.2 – Use Spring Security to configure Authentication and Authorization

#### Objective 5.3 – Define Method-level Security

### Section 6 – Spring Boot

#### Objective 6.1 – Spring Boot Feature Introduction

- **6.1.1** Explain and use Spring Boot features
- **6.1.2** Describe Spring Boot dependency management

#### Objective 6.2 – Spring Boot Properties and Autoconfiguration

- **6.2.1** Describe options for defining and loading properties
- **6.2.2** Utilize auto-configuration
- **6.2.3** Override default configuration

#### Objective 6.3 – Spring Boot Actuator

- **6.3.1** Configure Actuator endpoints
- **6.3.2** Secure Actuator HTTP endpoints
- **6.3.3** Define custom metrics
- **6.3.4** Define custom health indicators
