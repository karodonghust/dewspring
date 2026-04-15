package com.karo.dewspring.core;

/**
 * 可配置的 BeanFactory： 在BeanFactory 基础上增加容器级别的管理能力（说白了这里的能力是为容器服务的）
 * BeanFactory 只定义了“获取Bean”的能力，这个能力，是给使用者用的。
 * 但是容器本身还需要“启动”、“配置”、“销毁”等操作
 * 这些操作不应该暴露给普通的Bean使用者
 *
 * <p>
 * <pre>
 *         //使用者只关心拿到Bean
 *         BeanFactory factory = ...;
 *         Object service = factory.getBean("userService");
 *
 *         // 但是容器需要启动时将所有的单例都创建好
 *         ConfigurableBeanFactory factory = ...;
 *         factory.registerBeanDefinition(...);
 *         factory.preInstantiateSingleton(); // 容器启动时，预创建所有的单例
 *     </pre>
 * </p>
 *
 * <p>
 * 设计思路来自于Spring 的接口分层
 * BeanFactory面向消费者（拿Bean）
 * ConfigurableBeanFactory 面向框架启动者（管理容器生命周期）
 * 职责不同，接口就分开
 * </p>
 */
public interface ConfigurableBeanFactory extends BeanFactory {

    /**
     * 预实例化所有的单例Bean
     * 容器启动时调用，将所有的已注册singleton bean 提前创建并缓存
     * 而不是等到第一次调用才创建
     */
    void preInstantiateSingletons();

    void registerBeanDefinition(String name, BeanDefinition beanDefinition);

    boolean containsSingleton(String beanName);
}
