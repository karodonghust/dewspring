package com.karo.dewspring.core;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * BeanFactory 的核心实现。
 * <ul>
 *   <li>beanDefinitionMap — 存图纸（注册阶段写入）</li>
 *   <li>singletonObjects — 存单例实例（创建阶段写入，获取阶段读取）</li>
 *   <li>beanPostProcessors — 存BeanPostProcessor（用户写入，初始化回调前后读取）</li>
 * </ul>
 *
 * <p>工作流程
 *   <ol>
 *       <li>通过registerBeanDefinition 注册图纸——bean定义信息</li>
 *       <li>getBean 时根据图纸反射创建对象，递归注入依赖，调用 BeanPostProcessor before、执行初始化回调、
 *       调用 BeanPostProcessor after 、缓存单例</li>
 *       <li>preInstantiateSingleton 时批量创建所有单例</li>
 *   </ol>
 * </p>
 *
 * <p>当前限制
 * <ul>
 *     <li>只支持无参构造</li>
 *     <li>只支持字段注入</li>
 *     <li>不支持循环依赖</li>
 *     <li>创建过程中无线程安全保护</li>
 * </ul>
 * </p>
 * <p>对应Spring的DefaultListableBeanFactory,它是Spring 中最终落地的BeanFactory实现</p>
 */

public class DefaultListableBeanFactory implements ConfigurableBeanFactory {

    private final Map<String, BeanDefinition> beanDefinitionMap = new HashMap<>();
    private final Map<String, Object> singletonObjects = new ConcurrentHashMap<>();
    private final List<BeanPostProcessor> beanPostProcessors = new ArrayList<>();

    /**
     * 目前仅支持手动注册bpp，不支持自动扫描
     * @param beanPostProcessor
     */
    public void addBeanPostProcessor(BeanPostProcessor beanPostProcessor) {
        this.beanPostProcessors.add(beanPostProcessor);
    }

    /**
     * 根据 name 获取 Bean 实例，获取的 Bean 可能是被bpp包装或替换后的对象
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
            for (BeanPostProcessor bp : beanPostProcessors) {
                obj = bp.postProcessBeforeInitialization(obj, name);
            }
            if (obj instanceof InitializingBean) {
                ((InitializingBean) obj).afterPropertiesSet();
            }
            for (BeanPostProcessor bp : beanPostProcessors){
                obj = bp.postProcessAfterInitialization(obj,name);
            }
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

    @Override
    public void registerBeanDefinition(String name, BeanDefinition beanDefinition) {
        beanDefinitionMap.put(name, beanDefinition);
    }

    @Override
    public boolean containsSingleton(String beanName) {
        return singletonObjects.containsKey(beanName);
    }

    @Override
    public void preInstantiateSingletons() {
        for (String beanName : beanDefinitionMap.keySet()) {
            getBean(beanName);
        }
    }


}
