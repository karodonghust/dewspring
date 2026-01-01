package com.karo.dewspring.core;

public class SimpleBeanDefinition implements BeanDefinition {

    private Class<?> beanClass;

    public SimpleBeanDefinition(Class<?> beanClass) {
        this.beanClass = beanClass;
    }

    @Override
    public Class<?> getBeanClass() {
        return beanClass;
    }
}
