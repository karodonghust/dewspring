package com.karo.dewspring.core;

import com.karo.dewspring.demo.db.DataSourceConfig;
import com.karo.dewspring.demo.db.SimpleConnectionPool;
import com.karo.dewspring.demo.user.UserRepository;
import com.karo.dewspring.demo.user.UserService;
import com.karo.dewspring.demo.user.UserServiceInterface;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;

public class DefaultListableBeanFactoryTest {


    void registerDbBeans(DefaultListableBeanFactory factory) {
        BeanDefinition dataSourceConfigDefinition = new SimpleBeanDefinition(DataSourceConfig.class);
        factory.registerBeanDefinition("dataSourceConfig", dataSourceConfigDefinition);

        BeanDefinition simpleConnectionPoolDefinition = new SimpleBeanDefinition(SimpleConnectionPool.class);
        simpleConnectionPoolDefinition.addPropertyRef(new PropertyRef("dataSourceConfig", "dataSourceConfig"));
        factory.registerBeanDefinition("simpleConnectionPool", simpleConnectionPoolDefinition);
    }

    void registerUserBeans(DefaultListableBeanFactory factory) {

        BeanDefinition userRepositoryDefinition = new SimpleBeanDefinition(UserRepository.class);
        factory.registerBeanDefinition("userRepository", userRepositoryDefinition);

        BeanDefinition userServiceDefinition = new SimpleBeanDefinition(UserService.class);
        userServiceDefinition.addPropertyRef(new PropertyRef("userRepository", "userRepository"));
        factory.registerBeanDefinition("userService", userServiceDefinition);


    }

    @Test
    void BeanFactoryTest() {
        DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
        registerUserBeans(factory);

        UserService userService = (UserService) factory.getBean("userService");
        UserRepository userRepository = (UserRepository) factory.getBean("userRepository");

        Assertions.assertNotNull(userService.getUserRepository());
        Assertions.assertSame(userService.getUserRepository(), userRepository);
    }

    @Test
    void preInstantiateSingletonTest() {
        DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
        registerUserBeans(factory);

        Assertions.assertFalse(factory.containsSingleton("userService"));

        factory.preInstantiateSingletons();

        Assertions.assertTrue(factory.containsSingleton("userService"));
    }

    @Test
    void afterPropertiesSetTest() {
        DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
        registerDbBeans(factory);

        SimpleConnectionPool simpleConnectionPool = (SimpleConnectionPool) factory.getBean("simpleConnectionPool");

        Assertions.assertTrue(simpleConnectionPool.getInitialized());
        Assertions.assertTrue(simpleConnectionPool.getDepInjectedBeforeInitialized());
    }

    @Test
    void postProcessorTest(){
        DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
        TrackingBeanPostProcessor bp = new TrackingBeanPostProcessor();
        factory.addBeanPostProcessor(bp);
        registerUserBeans(factory);

        factory.getBean("userService");

        Assertions.assertTrue(bp.beforeCalled);
        Assertions.assertTrue(bp.afterCalled);
    }

    @Test
    void beanWrapTest(){
        DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
        ProxyBeanPostProcessor bp = new ProxyBeanPostProcessor();
        factory.addBeanPostProcessor(bp);
        registerUserBeans(factory);

        Object service = factory.getBean("userService");


        Assertions.assertTrue(Proxy.isProxyClass(service.getClass()));
        Assertions.assertInstanceOf(UserServiceInterface.class, service);
        Assertions.assertFalse(service instanceof UserService);
    }
}
