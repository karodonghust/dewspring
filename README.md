# dewspring

dewspring 是一个跟随 Spring 源码学习、按需求逐步演进的「简配版 Spring」框架。
目标是依次实现 IoC、AOP、事务等核心能力，并通过版本演进的方式理解 Spring 的设计哲学。

---

## 版本规划（简要）

- **v0.1.0**：最小 BeanFactory（当前版本）
- v0.2.x：容器级单例（Bean 缓存）
- v0.3.x：最简单的依赖注入（属性注入）
- v0.4.x：Bean 生命周期与初始化回调
- v0.5.x：极简 BeanPostProcessor（为 AOP 铺路）
- 后续：AOP、事务管理等

---

## v0.1.0：最小 BeanFactory

### 功能说明

v0.1.0 只做一件事：提供一个**最小可用的 Bean 工厂**。

目前支持：

- `BeanDefinition`
    - 只保存 `beanClass`，用于描述要创建的 Bean 类型。
- `DefaultListableBeanFactory`
    - 内部维护 `Map<String, BeanDefinition>`。
    - 提供：
        - `registerBeanDefinition(String name, BeanDefinition beanDefinition)`
        - `getBean(String name)`：根据 name 查找 `BeanDefinition`，通过反射创建一个新的实例并返回。

**注意：**

- 每次调用 `getBean(name)` 都会创建一个新对象；
- 尚未支持：
    - 单例缓存
    - 依赖注入（Bean 之间的引用）
    - 生命周期回调
    - AOP、事务
