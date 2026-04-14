package com.karo.dewspring.core;


import java.util.List;

/**
 * Bean 的“定义信息”——图纸：对应 Spring 的 BeanDefinition，极简版。
 * <p>
 *     BeanDefinition 不持有真正的对象，它只描述“要创建什么样的对象”：
 *     是哪个类、需要注入哪些依赖。真正的对象由 BeanFactory 在运行时根据这份图纸创建
 * </p>
 *
 * <p>
 *     为什么要分开？因为Spring把“描述”和“实例”解耦了：
 *     注册阶段只需要图纸，不需要真正的把对象new出来。
 *     这样容器可以先收集所有的定义，再统一决定创建顺序、处理循环依赖等。
 * </p>
 */
public interface BeanDefinition {

    /** 返回需要创建的Bean的class对象 */
    Class<?> getBeanClass();

    /** 添加一个属性引用（字段注入依赖）*/
    void addPropertyRef(PropertyRef propertyRef);

    /** 返回所有属性引用*/
    List<PropertyRef> getPropertyRefs();

}
