package org.jeecg.modules.demo.xiaochi.mapper;

import java.util.Date;

import org.jeecg.modules.demo.xiaochi.entity.XcDailySummary;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 小吃店日报汇总表
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version:V1.0
 */
public interface XcDailySummaryMapper extends BaseMapper<XcDailySummary> {
    
    /**
     * 根据日期查询汇总记录
     * @param summaryDate 汇总日期
     * @return 日报汇总记录
     */
    XcDailySummary selectByDate(Date summaryDate);
}
