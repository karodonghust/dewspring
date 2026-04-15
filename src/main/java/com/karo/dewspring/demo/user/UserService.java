package com.karo.dewspring.demo.user;

import com.karo.dewspring.core.InitializingBean;

public class UserService implements InitializingBean {

    private UserRepository userRepository;


    public UserRepository getUserRepository() {
        return userRepository;
    }


    public void hello() {
        System.out.println("hello world!");
    }

    @Override
    public void afterPropertiesSet() {
        System.out.println("I have done some thing");
    }
}
