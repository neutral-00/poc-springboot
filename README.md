# 🍎 1.2.2 Access Beans in the Application Context - Starter

## 🎯 Learning objective

Practice the Spring Certified Professional objective **1.2.2: Access Beans in the Application Context**.

## 🛒 Fruit-shop task

The fruit shop has a `FruitCatalog` bean with apple and banana prices. Complete `FruitCatalogLookup` so it can retrieve that bean from the Spring application context in two ways:

- By type with `getBean(FruitCatalog.class)`.
- By bean name and type with `getBean("fruitCatalog", FruitCatalog.class)`.

The catalog definition is setup for this exercise. The focus is looking up an existing bean, not defining one.

## 📚 Just enough theory

- `ApplicationContext` is Spring's container for application beans.
- A type lookup is concise when exactly one bean of that type exists. No match or multiple matches cause an exception.
- A name-and-type lookup identifies a specific bean and checks its type.
- This exercise uses explicit lookup to practice the API. For a fixed dependency in ordinary application code, prefer constructor injection.

## 🛠️ Your task

1. Implement `findByType()` using a type-based lookup.
2. Implement `findByName()` using the bean name and type.
3. Run the tests and confirm both lookups return the expected fruit prices.

## ✅ Check your work

```bash
./mvnw test
```

The tests intentionally fail at first because both lookup methods throw `UnsupportedOperationException`. Replace those placeholders with the appropriate `ApplicationContext` lookups.

🏁 The completed example is on `1.2.2-access-beans-in-application-context`.
