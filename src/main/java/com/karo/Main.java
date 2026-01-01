package com.karo;

import com.karo.dewspring.core.BeanDefinition;
import com.karo.dewspring.core.DefaultListableBeanFactory;
import com.karo.dewspring.core.SimpleBeanDefinition;
import com.karo.dewspring.demo.UserService;

public class Main {
    public static void main(String[] args) {
        DefaultListableBeanFactory beanFactory = new DefaultListableBeanFactory();
        BeanDefinition beanDefinition = new SimpleBeanDefinition(UserService.class);
        beanFactory.registerBeanDefinition("userService", beanDefinition);
        UserService service = (UserService) beanFactory.getBean("userService");
        UserService service1 = (UserService) beanFactory.getBean("userService");
        service.hello();
        service1.hello();
        System.out.println(service1 == service);
    }
}