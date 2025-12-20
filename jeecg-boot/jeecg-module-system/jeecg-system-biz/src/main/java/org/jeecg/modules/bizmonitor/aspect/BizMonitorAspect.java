package org.jeecg.modules.bizmonitor.aspect;

import org.jeecg.modules.bizmonitor.annotation.BizMonitor;
import org.jeecg.modules.bizmonitor.entity.BizMonitorMetric;
import org.jeecg.modules.bizmonitor.service.IBizMonitorMetricService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.Date;

/**
 * 业务监控切面
 * 用于采集标记了@BizMonitor注解的方法指标
 */
@Aspect
@Component
public class BizMonitorAspect {

    @Autowired
    private IBizMonitorMetricService bizMonitorMetricService;

    @Around("@annotation(org.jeecg.modules.bizmonitor.annotation.BizMonitor)")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        MethodSignature signature = (MethodSignature) point.getSignature();
        Method method = signature.getMethod();
        BizMonitor monitor = method.getAnnotation(BizMonitor.class);

        // 执行方法
        Object result = point.proceed();

        // 保存业务指标快照
        saveBizMetric(monitor, result);

        return result;
    }

    /**
     * 保存业务指标
     * @param monitor 监控注解
     * @param result 方法执行结果
     */
    private void saveBizMetric(BizMonitor monitor, Object result) {
        BizMonitorMetric metric = new BizMonitorMetric();
        metric.setMetricCode(monitor.metricCode());
        metric.setMetricName(monitor.metricName());
        metric.setBizType(monitor.bizType());
        metric.setMetricUnit(monitor.unit());
        metric.setSnapshotTime(new Date());

        // 这里可以根据实际情况从result中提取指标值
        // 示例中默认设置为1，可以根据业务需要扩展
        metric.setMetricValue(1.0);

        bizMonitorMetricService.save(metric);
    }
}
