package com.karo.dewspring.core;

import java.util.ArrayList;
import java.util.List;

/**
 * BeanDefinition的最简实现
 *
 * <p>
 *     持有Bean的class 和一组PropertyRef（需要注入的依赖列表）。
 *     目前支持无参构造 + 字段注入，后续版本会扩展构造期注入能力。
 * </p>
 */
public class SimpleBeanDefinition implements BeanDefinition {

    private final Class<?> beanClass;
    private final List<PropertyRef> propertyRefs;

    public SimpleBeanDefinition(Class<?> beanClass) {
        this.beanClass = beanClass;
        this.propertyRefs = new ArrayList<>();
    }

    public void addPropertyRef(PropertyRef propertyRef) {
        propertyRefs.add(propertyRef);
    }

    public List<PropertyRef> getPropertyRefs() {
        return propertyRefs;
    }

    @Override
    public Class<?> getBeanClass() {
        return beanClass;
    }
}
