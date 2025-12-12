package org.jeecg.modules.demo.xiaochi.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

import org.jeecg.modules.demo.xiaochi.entity.XcDailySummary;
import org.jeecg.modules.demo.xiaochi.entity.XcSales;
import org.jeecg.modules.demo.xiaochi.mapper.XcDailySummaryMapper;
import org.jeecg.modules.demo.xiaochi.mapper.XcSalesMapper;
import org.jeecg.modules.demo.xiaochi.service.IXcSalesService;
import org.jeecg.common.system.base.service.impl.JeecgServiceImpl;
import org.jeecg.common.util.oConvertUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

/**
 * @Description: 小吃店销售记录表
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version:V1.0
 */
@Service
public class XcSalesServiceImpl extends JeecgServiceImpl<XcSalesMapper, XcSales> implements IXcSalesService {

    @Autowired
    private XcDailySummaryMapper xcDailySummaryMapper;
    
    @Autowired
    private XcSalesMapper xcSalesMapper;
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean createSales(XcSales xcSales) {
        // 计算销售总额
        BigDecimal totalAmount = xcSales.getPrice().multiply(new BigDecimal(xcSales.getQuantity()));
        xcSales.setTotalAmount(totalAmount);
        
        // 计算毛利
        BigDecimal profitPerUnit = xcSales.getPrice().subtract(xcSales.getCostPrice());
        BigDecimal totalProfit = profitPerUnit.multiply(new BigDecimal(xcSales.getQuantity()));
        xcSales.setProfit(totalProfit);
        
        // 设置销售时间
        if (xcSales.getSaleTime() == null) {
            xcSales.setSaleTime(new Date());
        }
        
        // 保存销售记录
        boolean result = this.save(xcSales);
        
        // 更新日报汇总
        if (result) {
            this.generateDailySummary(new Date());
        }
        
        return result;
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean generateDailySummary(Date date) {
        // 先查询是否已存在该日期的汇总记录
        XcDailySummary existingSummary = xcDailySummaryMapper.selectByDate(date);
        
        // 获取当天的销售统计数据
        Map<String, Object> summaryData = xcSalesMapper.getDaySummary(date);
        
        // 获取热销商品
        String bestSellingGoods = xcSalesMapper.getBestSellingGoods(date);
        
        if (summaryData != null) {
            BigDecimal totalSales = summaryData.get("totalSales") != null ? 
                new BigDecimal(summaryData.get("totalSales").toString()) : BigDecimal.ZERO;
            BigDecimal totalProfit = summaryData.get("totalProfit") != null ? 
                new BigDecimal(summaryData.get("totalProfit").toString()) : BigDecimal.ZERO;
            Integer totalCount = summaryData.get("totalCount") != null ? 
                Integer.parseInt(summaryData.get("totalCount").toString()) : 0;
            
            if (existingSummary != null) {
                // 更新现有记录
                existingSummary.setTotalSales(totalSales);
                existingSummary.setTotalProfit(totalProfit);
                existingSummary.setTotalCount(totalCount);
                existingSummary.setBestSellingGoods(bestSellingGoods);
                xcDailySummaryMapper.updateById(existingSummary);
            } else {
                // 创建新记录
                XcDailySummary newSummary = new XcDailySummary();
                newSummary.setSummaryDate(date);
                newSummary.setTotalSales(totalSales);
                newSummary.setTotalProfit(totalProfit);
                newSummary.setTotalCount(totalCount);
                newSummary.setBestSellingGoods(bestSellingGoods);
                xcDailySummaryMapper.insert(newSummary);
            }
            return true;
        }
        return false;
    }
}