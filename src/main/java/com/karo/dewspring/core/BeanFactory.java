package com.karo.dewspring.core;

/**
 * 最小版 BeanFactory：只负责按名称获取 Bean。
 * 对应 Spring 的 org.springframework.beans.factory.BeanFactory。
 */
public interface BeanFactory {

    /**
     * 根据 name 获取 Bean 实例。
     */
    Object getBean(String name);

}
