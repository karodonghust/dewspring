package com.karo.dewspring.core;

import com.karo.dewspring.demo.db.DataSourceConfig;
import com.karo.dewspring.demo.db.SimpleConnectionPool;
import com.karo.dewspring.demo.user.UserRepository;
import com.karo.dewspring.demo.user.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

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
}
