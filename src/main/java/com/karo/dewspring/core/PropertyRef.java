package com.karo.dewspring.core;

/**
 * 属性引用：描述“某个字段要注入哪个bean”。
 *
 * <p>
 *     比如UserService 里有一个OrderService 类型的字段，
 *     那对应的PropertyRef 就是fieldName = 'orderService',beanName = 'orderService'。
 *     目前只支持byName注入。
 * </p>
 */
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
