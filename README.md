# dewspring

dewspring 是一个跟随 Spring 源码学习、按需求逐步演进的「简配版 Spring」框架。
目标是依次实现 IoC、AOP、事务等核心能力，并通过版本演进的方式理解 Spring 的设计哲学。

---

## 版本规划（简要）

- v0.1.0：最小 BeanFactory
- v0.2.0：容器级单例（Bean 缓存）
- v0.3.0：最简单的依赖注入（属性注入）
- **v0.4.0：Bean 生命周期与初始化回调 (初始化)（当前版本）**
- v0.5.x：极简 BeanPostProcessor（为 AOP 铺路）
- 后续：AOP、事务管理等

---

## v0.1.0：最小 BeanFactory

v0.1.0 只做一件事：提供一个**最小可用的 Bean 工厂**。

## v0.2.0：支持单例

v0.2.0 增加了一个容器来实现bean的缓存

## v0.3.0: 支持最简单的依赖注入

v0.3.0 为beanFactory 添加了依赖注入的能力

- 增加了BeanDefinition的字段，从而支持依赖注入
- 修改了架构，将测试方式从main调整为junit


## v0.4.0: 增加Bean初始化回调

v0.4.0 为Bean的生命周期添加了初始化回调步骤

- 增加了ConfigurableBeanFactory 并将计划暴露给容器的方法提取到该接口
- 增加了InitializingBean接口，用来在完成依赖注入后进行回调
- fix了v0.2.0 增加了preInstantiateSingletons 增加统一创建所有单例Bean的能力