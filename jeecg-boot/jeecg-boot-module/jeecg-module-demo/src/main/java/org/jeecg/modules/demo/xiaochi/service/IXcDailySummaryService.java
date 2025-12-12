package org.jeecg.modules.demo.xiaochi.service;

import java.util.Date;

import org.jeecg.modules.demo.xiaochi.entity.XcDailySummary;
import org.jeecg.common.system.base.service.JeecgService;

/**
 * @Description: 小吃店日报汇总表
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version:V1.0
 */
public interface IXcDailySummaryService extends JeecgService<XcDailySummary> {
    
    /**
     * 根据日期查询汇总记录
     * @param summaryDate 汇总日期
     * @return 日报汇总记录
     */
    XcDailySummary getByDate(Date summaryDate);
    
    /**
     * 重新生成指定日期的汇总
     * @param date 汇总日期
     * @return 是否成功
     */
    boolean regenerateSummary(Date date);
}
