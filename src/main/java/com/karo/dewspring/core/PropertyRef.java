package com.karo.dewspring.core;

public class PropertyRef {

    String fieldName;
    String beanName;

    public PropertyRef(String fieldName, String beanName) {
        this.fieldName = fieldName;
        this.beanName = beanName;
    }

    public String getBeanName() {
        return beanName;
    }

    public void setBeanName(String beanName) {
        this.beanName = beanName;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }
}
