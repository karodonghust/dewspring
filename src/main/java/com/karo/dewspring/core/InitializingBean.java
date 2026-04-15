package com.karo.dewspring.core;

/**
 * 初始化回调接口
 *
 * <p>
 * 实现了本接口的Bean，会在容器完成依赖注入以后、将Bean放入单例池之前，会自动调用afterPropertiesSet()
 * </p>
 *
 * <p>设计思路</p>
 *     <ul>
 *         <li>对应Spring的InitializingBean，是Bean生命周期的“初始化阶段”的入口</li>
 *         <li>让Bean有机会在所有属性就绪后执行自定义逻辑，比如校验、资源加载、缓存预热等</li>
 *         <li>接口注入的方式比构造方法更安全——此时依赖已经注入完毕</li>
 *     </ul>
 *
 * <p>使用场景</p>
 *     <ul>
 *         <li>Bean 创建后需要做校验（检查必要属性是否为 null)</li>
 *         <li>需要预热缓存、建立连接等启动逻辑</li>
 *     </ul>
 *
 * <p>当前限制</p>
 *     <ul>
 *         <li>目前仅支持回调方式，暂不支持@PostConstruct 注解和 init-method 配置</li>
 *     </ul>
 *
 * @see DefaultListableBeanFactory#getBean(String)
 */
public interface InitializingBean {

    /**
     * 在所有属性注入完成后由容器调用。
     */
    public void afterPropertiesSet();
}
