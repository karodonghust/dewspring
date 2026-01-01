package com.karo.dewspring.core;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 极简版 BeanFactory 实现：
 * - 内部用 Map 存 BeanDefinition（图纸）
 * - getBean 时用反射创建对象
 * <p>
 * 注意：目前只实现老师已经讲到的内容：
 * 1）容器是一个 Map
 * 2）value 是 JavaBean（我们这里通过 BeanDefinition 的 beanClass 反射创建）
 */

public class DefaultListableBeanFactory implements BeanFactory {

    private Map<String, BeanDefinition> beanDefinitionMap = new HashMap<>();

    /**
     * 根据 name 获取 Bean 实例。
     *
     * @param name
     */
    @Override
    public Object getBean(String name) {
        Objects.requireNonNull(name, "bean name 不能为空");
        BeanDefinition beanDefinition = beanDefinitionMap.get(name);
        if (beanDefinition == null) {
            throw new IllegalArgumentException("bean not found");
        }
        try {
            return beanDefinition.getBeanClass().getDeclaredConstructor().newInstance();
        } catch (InstantiationException | InvocationTargetException | NoSuchMethodException |
                 IllegalAccessException e) {
            throw new RuntimeException(e);

        }
    }

    public void registerBeanDefinition(String name, BeanDefinition beanDefinition) {
        beanDefinitionMap.put(name, beanDefinition);
    }
}
