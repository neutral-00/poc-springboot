# 🍎 1.5.2 Use a BeanFactoryPostProcessor and a BeanPostProcessor - Finished

## 🎯 Learning objective

This solution practices the Spring Certified Professional objective **1.5.2: Use a BeanFactoryPostProcessor and a BeanPostProcessor**.

## 🛒 Fruit-shop task

Before creating the fruit offer bean, Spring adjusts its bulk discount to 15%. As the offer bean is created and initialized, another processor records when the instance passes through the before- and after-initialization phases.

## 📚 Just enough theory

- A `BeanFactoryPostProcessor` works with bean definitions after they are loaded but before regular beans are instantiated.
- A `BeanPostProcessor` works with bean instances before and after initialization callbacks.
- Use the factory processor to change bean metadata, not to retrieve and initialize application beans early.
- Post-processors are infrastructure beans, so their `@Bean` factory methods should be `static`.

## ⚙️ How it works

`FruitOfferDefinitionConfigurer` changes the `discountPercentage` property on the `fruitOffer` bean definition. Spring applies that value when it later creates the offer bean, so the factory processor does not need to retrieve the bean instance.

`FruitOfferLifecycleRecorder` records the offer instance before and after initialization. The event list confirms that `BeanPostProcessor` callbacks surround `InitializingBean.afterPropertiesSet()`. Both processors are registered using static `@Bean` methods so Spring can discover them during container setup.

### How Spring invokes the processors

Spring first processes `FruitShopConfiguration` and registers bean definitions for its `@Bean` methods. During context refresh, it creates the registered `BeanFactoryPostProcessor` beans and invokes their `postProcessBeanFactory` methods before regular beans are instantiated. Spring invokes this callback because the processor bean is registered and implements `BeanFactoryPostProcessor`; the `static` factory method does not itself trigger the callback.

The factory method is static so Spring can create this early processor without first instantiating `FruitShopConfiguration`. The configuration class is instantiated later when Spring needs its non-static `fruitOffer()` factory method. Spring similarly registers `BeanPostProcessor` beans before regular beans are created; those processors then run around each bean's initialization callbacks.

See [FruitOfferDefinitionConfigurer.java](./src/main/java/com/lousing/poc/fruitshop/FruitOfferDefinitionConfigurer.java), [FruitOfferLifecycleRecorder.java](./src/main/java/com/lousing/poc/fruitshop/FruitOfferLifecycleRecorder.java), [FruitShopConfiguration.java](./src/main/java/com/lousing/poc/fruitshop/FruitShopConfiguration.java), and [FruitOfferPostProcessorTest.java](./src/test/java/com/lousing/poc/fruitshop/FruitOfferPostProcessorTest.java).

## ✅ Check your work

```bash
./mvnw test
```

The tests verify that the bean-definition change yields a 15% discount and that the instance processing order is `beforeInitialization`, `initialization`, `afterInitialization`.

### 🌐 View test results in a browser

On Linux, run the tests, generate the HTML report, and open it in your default browser:

```bash
./mvnw test surefire-report:report && xdg-open target/reports/surefire.html
```

The report is generated at `target/reports/surefire.html`. If `xdg-open` is unavailable, open that HTML file in a browser manually.

🧠 Review the concepts with the [quiz](./quiz.md).

🏁 The completed example is on `1.5.2-use-beanfactorypostprocessor-and-beanpostprocessor`.
