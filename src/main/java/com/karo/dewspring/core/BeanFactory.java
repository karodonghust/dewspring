package com.karo.dewspring.core;

/**
 * 最小版 BeanFactory：只负责按名称获取 Bean。
 * <p>
 *     这是容器的最基础接口，只定义了一个能力：根据名字拿到Bean实例。
 *     它是给bean的使用者的——使用者不需要知道bean怎么创建、什么时候创建
 *     只需要拿到就可以用
 * </p>
 * <p>
 *     设计思路对应Spring的 org.springframework.beans.factory.BeanFactory
 *     Spring在这个接口的基础上层层扩展，但核心思想不变：
 *     “BeanFactory”是“拿bean的最小契约”。
 * </p>
 */
public interface BeanFactory {

    /**
     * 根据 name 获取 Bean 实例。
     */
    Object getBean(String name);

}
