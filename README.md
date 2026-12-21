# 🍎 1.3.2 Demonstrate the purpose of Profiles - Starter

## 🎯 Learning objective

Practice the Spring Certified Professional objective **1.3.2: Demonstrate the purpose of Profiles**.

## 🛒 Fruit-shop task

The fruit shop normally gives a 10% bulk discount, but wants to offer a 15% discount during its summer promotion. The summer test activates the `summer` profile and expects that profile's discount.

## 📚 Just enough theory

- Spring profiles let an application select configuration for a particular environment or operating mode.
- Spring Boot loads `application-{profile}.properties` when that profile is active, in addition to the default `application.properties`.
- `@ActiveProfiles` activates a profile for a Spring test; deployments can activate one through `spring.profiles.active` or `SPRING_PROFILES_ACTIVE`.

## 🛠️ Your task

1. Run the tests and notice that the summer-profile test uses the default 10% discount.
2. Add `src/main/resources/application-summer.properties`.
3. Set `fruitshop.bulk-discount-percent` to `15` in that file.
4. Run the tests again and confirm that the summer promotion gives a `100.00` subtotal a price of `85.00`, while the default profile still gives `90.00`.

## ✅ Check your work

```bash
./mvnw test
```

The summer-profile test intentionally fails until the profile-specific property file is added. It currently falls back to the 10% default.

🏁 The completed example is on `1.3.2-demonstrate-the-purpose-of-profiles`.
