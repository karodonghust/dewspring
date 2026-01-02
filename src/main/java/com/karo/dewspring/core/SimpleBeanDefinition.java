package com.karo.dewspring.core;

import java.util.ArrayList;
import java.util.List;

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
