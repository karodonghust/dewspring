package com.karo.dewspring.demo.db;

import com.karo.dewspring.core.InitializingBean;

public class SimpleConnectionPool implements InitializingBean {

    private boolean initialized = false;
    private boolean depInjectedBeforeInitialized = false;

    public DataSourceConfig dataSourceConfig;

    @Override
    public void afterPropertiesSet() {
        initialized = true;
        depInjectedBeforeInitialized = dataSourceConfig != null;
        System.out.println("进行连接池初始化");
    }

    public boolean getInitialized() {
        return initialized;
    }

    public boolean getDepInjectedBeforeInitialized() {
        return depInjectedBeforeInitialized;
    }
}
