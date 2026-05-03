package com.karo.dewspring.core;

/**
 * bean初始化前后的统一扩展点。
 *
 * <p>
 *     初始化回调（如{@link InitializingBean} ）解决的是bean在初始化阶段自己要干什么
 *     {@link BeanPostProcessor} 解决的是容器如何在一批 bean 的初始化前后统一介入
 * </p>
 *
 * <p>
 *     在当前版本中，容器会在 Bean 初始化方法执行前后分别调用该接口：
 *     before 阶段可用于在初始化前做容器级准备
 *     after  阶段可用于在初始化后返回原对象，包装对象或代理对象
 * </p>
 *
 * <p>
 *     当前版本支持：
 *     before / after 两个处理阶段
 *     processor 返回新对象，并影响容器最终暴露的 bean 。
 * </p>
 *
 * <p>
 *     当前版本暂不支持：
 *     自动扫描 {@code BeanPostProcessor};
 *     processor 排序；
 *     完整AOP 能力
 * </p>
 *
 * <p>对应Spring源码中的 {@code org.springframework.beans.factory.config.BeanPostProcessor} </p>
 */
public interface BeanPostProcessor {
    /**
     * 初始化前做准备工作
     * @param bean 当前正在初始化的 Bean 实例
     * @param beanName Bean名称
     * @return 处理后的Bean
     */
    Object postProcessBeforeInitialization(Object bean, String beanName);

    /**
     * 初始化后做准备工作
     * @param bean 当前正在初始化的 Bean 实例
     * @param beanName Bean名称
     * @return 处理后的Bean
     */
    Object postProcessAfterInitialization(Object bean, String beanName);
}
