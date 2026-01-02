package com.karo.dewspring.demo.user;

public class UserService {

    private UserRepository userRepository;


    public UserRepository getUserRepository() {
        return userRepository;
    }


    public void hello() {
        System.out.println("hello world!");
    }
}
