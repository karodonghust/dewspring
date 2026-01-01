package com.karo.dewspring.core;


/**
 * Bean 的“定义信息”：对应 Spring 的 BeanDefinition，极简版。
 */
public interface BeanDefinition {

    Class<?> getBeanClass();

}
