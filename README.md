# 🍎 1.2.2 Access Beans in the Application Context - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.2.2: Access Beans in the Application Context**.

## ⚙️ Looking up the fruit catalog

`FruitShopConfiguration` registers the catalog as a Spring bean. Spring uses the `@Bean` method name, `fruitCatalog`, as its default bean name.

`FruitCatalogLookup` demonstrates two ways to retrieve the registered bean:

- `applicationContext.getBean(FruitCatalog.class)` looks it up by type. This works when exactly one bean of that type exists.
- `applicationContext.getBean("fruitCatalog", FruitCatalog.class)` selects it by name and checks the expected type.

A type lookup throws an exception if there is no matching bean or if multiple beans match. A name-and-type lookup is useful when selecting a specific bean.

This lesson uses explicit lookup to practice the `ApplicationContext` API. For a fixed dependency in ordinary application code, prefer constructor injection.

See [FruitCatalogLookup.java](./src/main/java/com/lousing/poc/fruitshop/FruitCatalogLookup.java), [FruitShopConfiguration.java](./src/main/java/com/lousing/poc/fruitshop/FruitShopConfiguration.java), and [FruitCatalogLookupTest.java](./src/test/java/com/lousing/poc/fruitshop/FruitCatalogLookupTest.java).

## ✅ Verify it

```bash
./mvnw test
```

### 🌐 View test results in a browser

On Linux, run the tests, generate the HTML report, and open it in your default browser:

```bash
./mvnw test surefire-report:report && xdg-open target/reports/surefire.html
```

The report is generated at `target/reports/surefire.html`. If `xdg-open` is unavailable, open that HTML file in a browser manually.

🧑‍💻 For the hands-on exercise, start from `1.2.2-access-beans-in-application-context-start`.

🧠 Review the concepts with the [quiz](./quiz.md).
