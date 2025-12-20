package org.jeecg.modules.bizmonitor.annotation;

import java.lang.annotation.*;

/**
 * 业务监控注解
 * 用于标记需要采集业务指标的方法
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface BizMonitor {
    
    /**
     * 指标编码
     */
    String metricCode();
    
    /**
     * 指标名称
     */
    String metricName();
    
    /**
     * 业务类型
     */
    String bizType() default "";
    
    /**
     * 指标单位
     */
    String unit() default "";
}
