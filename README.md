# 🍎 1.5.2 Use a BeanFactoryPostProcessor and a BeanPostProcessor - Starter

## 🎯 Learning objective

Practice the Spring Certified Professional objective **1.5.2: Use a BeanFactoryPostProcessor and a BeanPostProcessor**.

## 🛒 Fruit-shop task

Before creating the fruit offer bean, Spring should adjust its configured bulk discount to 15%. As the offer bean is created and initialized, another processor should record when the bean passes through the before- and after-initialization phases.

## 📚 Just enough theory

- A `BeanFactoryPostProcessor` works with bean definitions after they are loaded but before regular beans are instantiated.
- A `BeanPostProcessor` works with bean instances before and after initialization callbacks.
- Use the factory processor to change bean metadata, not to retrieve and initialize application beans early.
- Post-processors are infrastructure beans, so their `@Bean` factory methods should be `static`.

## 🛠️ Your task

1. Run the tests and observe that the offer still uses the 10% default and the processor journal lacks its before/after events.
2. In `FruitOfferDefinitionConfigurer`, set the `fruitOffer` bean definition's `discountPercentage` property to `15`.
3. In `FruitOfferLifecycleRecorder`, record `beforeInitialization` and `afterInitialization` for the `FruitOffer` bean.
4. Run the tests again and confirm that a `100.00` subtotal becomes `85.00` and that the event order is `beforeInitialization`, `initialization`, `afterInitialization`.

## ✅ Check your work

```bash
./mvnw test
```

The focused tests intentionally fail because both post-processor methods are left unfinished: the bean-definition value is unchanged, and the instance lifecycle events are not recorded.

🏁 The completed example is on `1.5.2-use-beanfactorypostprocessor-and-beanpostprocessor`.
