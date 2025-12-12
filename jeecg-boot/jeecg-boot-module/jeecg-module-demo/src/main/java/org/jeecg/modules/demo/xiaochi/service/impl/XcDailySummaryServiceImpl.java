package org.jeecg.modules.demo.xiaochi.service.impl;

import java.util.Date;

import org.jeecg.modules.demo.xiaochi.entity.XcDailySummary;
import org.jeecg.modules.demo.xiaochi.mapper.XcDailySummaryMapper;
import org.jeecg.modules.demo.xiaochi.service.IXcDailySummaryService;
import org.jeecg.modules.demo.xiaochi.service.IXcSalesService;
import org.jeecg.common.system.base.service.impl.JeecgServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

/**
 * @Description: 小吃店日报汇总表
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version:V1.0
 */
@Service
public class XcDailySummaryServiceImpl extends JeecgServiceImpl<XcDailySummaryMapper, XcDailySummary> implements IXcDailySummaryService {

    @Autowired
    private XcDailySummaryMapper xcDailySummaryMapper;
    
    @Autowired
    private IXcSalesService xcSalesService;
    
    @Override
    public XcDailySummary getByDate(Date summaryDate) {
        return xcDailySummaryMapper.selectByDate(summaryDate);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean regenerateSummary(Date date) {
        // 先删除原有的汇总记录
        QueryWrapper<XcDailySummary> wrapper = new QueryWrapper<>();
        wrapper.eq("summary_date", date);
        xcDailySummaryMapper.delete(wrapper);
        
        // 重新生成汇总
        return xcSalesService.generateDailySummary(date);
    }
}