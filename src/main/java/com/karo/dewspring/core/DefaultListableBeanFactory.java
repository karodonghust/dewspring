package com.karo.dewspring.core;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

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

    private final Map<String, BeanDefinition> beanDefinitionMap = new HashMap<>();
    private final Map<String, Object> singletonObjects = new ConcurrentHashMap<>();

    /**
     * 根据 name 获取 Bean 实例。
     *
     * @param name bean name
     */
    @Override
    public Object getBean(String name) {
        Objects.requireNonNull(name, "bean name 不能为空");
        Object existing = singletonObjects.get(name);
        if (existing != null) {
            return existing;
        }
        BeanDefinition beanDefinition = beanDefinitionMap.get(name);
        if (beanDefinition == null) {
            throw new IllegalArgumentException("bean not found:" + name);
        }
        try {
            Object obj = beanDefinition.getBeanClass().getDeclaredConstructor().newInstance();
            populateDependencies(obj, beanDefinition.getPropertyRefs());
            singletonObjects.put(name, obj);
            return obj;
        } catch (InstantiationException | InvocationTargetException | NoSuchMethodException |
                 IllegalAccessException e) {
            throw new RuntimeException(e);

        }
    }

    private void populateDependencies(Object bean, List<PropertyRef> propertyRefs) {
        if (null == propertyRefs || propertyRefs.isEmpty()) {
            return;
        }
        for (PropertyRef propertyRef : propertyRefs) {
            try {
                Field field = bean.getClass().getDeclaredField(propertyRef.getFieldName());
                field.setAccessible(true);
                field.set(bean, getBean(propertyRef.beanName));
            } catch (NoSuchFieldException | IllegalAccessException e) {
                throw new RuntimeException("字段注入失败:" + propertyRef.getFieldName(), e);
            }
        }

    }

    public void registerBeanDefinition(String name, BeanDefinition beanDefinition) {
        beanDefinitionMap.put(name, beanDefinition);
    }
}
