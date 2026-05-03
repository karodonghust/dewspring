# dewspring

dewspring 是一个跟随 Spring 源码学习、按需求逐步演进的「简配版 Spring」框架。
目标是依次实现 IoC、AOP、事务等核心能力，并通过版本演进的方式理解 Spring 的设计哲学。

---

## 版本规划（简要）

- v0.1.0：最小 BeanFactory
- v0.2.0：容器级单例（Bean 缓存）
- v0.3.0：最简单的依赖注入（属性注入）
- v0.4.0：Bean 生命周期与初始化回调 (初始化)
- **v0.5.0：极简 BeanPostProcessor（为 AOP 铺路）（当前版本）**
- v0.6.0：自动识别并注册 BeanPostProcessor
- v0.7.0：基于 JDK 动态代理实现极简 AOP
- v0.8.0：支持切点 / 方法匹配
- v0.9.0：BeanFactoryPostProcessor 与 BeanDefinition 扩展
- 后续：事务管理等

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

## v0.5.0: 极简 BeanPostProcessor（为 AOP 铺路）

- 增加了BeanPostProcessor,用来让容器在初始化回调前后统一介入Bean创建流程
- 修改了getBean方法内的逻辑，让初始化回调前后会调用BPP
- 增加了beanPostProcessors，用来手工注册BPP