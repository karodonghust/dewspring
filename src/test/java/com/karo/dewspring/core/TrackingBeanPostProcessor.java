package com.karo.dewspring.core;

public class TrackingBeanPostProcessor implements BeanPostProcessor {

    public boolean beforeCalled = false;
    public boolean afterCalled = false;


    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) {
        this.beforeCalled = true;
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) {
        this.afterCalled = true;
        return bean;
    }
}
