package com.karo.dewspring.core;

import com.karo.dewspring.demo.user.UserServiceInterface;

import java.lang.reflect.Proxy;

public class ProxyBeanPostProcessor implements BeanPostProcessor {
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) {
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) {
        if (bean instanceof UserServiceInterface) {
            Object finalBean = bean;
            bean = Proxy.newProxyInstance(
                    bean.getClass().getClassLoader(),
                    new Class[]{UserServiceInterface.class},
                    (proxy,method,args) -> {
                        Object result = method.invoke(finalBean,args);
                        return result;
                    }
            );
        }
        return bean;
    }
}
