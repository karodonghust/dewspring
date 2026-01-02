package com.karo.dewspring.core;

import com.karo.dewspring.demo.user.UserRepository;
import com.karo.dewspring.demo.user.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DefaultListableBeanFactoryTest {

    @Test
    void inject() {
        DefaultListableBeanFactory factory = new DefaultListableBeanFactory();

        BeanDefinition userRepositoryDefinition = new SimpleBeanDefinition(UserRepository.class);
        factory.registerBeanDefinition("userRepository", userRepositoryDefinition);

        BeanDefinition userServiceDefinition = new SimpleBeanDefinition(UserService.class);
        userServiceDefinition.addPropertyRef(new PropertyRef("userRepository", "userRepository"));
        factory.registerBeanDefinition("userService", userServiceDefinition);

        UserService userService = (UserService) factory.getBean("userService");
        UserRepository userRepository = (UserRepository) factory.getBean("userRepository");

        Assertions.assertNotNull(userService.getUserRepository());
        Assertions.assertSame(userService.getUserRepository(), userRepository);
    }
}
