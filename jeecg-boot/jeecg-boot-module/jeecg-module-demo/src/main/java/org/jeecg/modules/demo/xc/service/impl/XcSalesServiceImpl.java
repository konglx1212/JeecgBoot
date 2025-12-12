package org.jeecg.modules.demo.xc.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.jeecg.modules.demo.xc.entity.XcSales;
import org.jeecg.modules.demo.xc.mapper.XcSalesMapper;
import org.jeecg.modules.demo.xc.service.IXcSalesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * @Description: 销售记录表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
@Service
public class XcSalesServiceImpl extends ServiceImpl<XcSalesMapper, XcSales> implements IXcSalesService {

	@Autowired
	private XcSalesMapper xcSalesMapper;
	
	@Override
	public List<XcSales> getSalesByDate(String saleDate) {
		return xcSalesMapper.selectBySaleDate(saleDate);
	}
	
	@Override
	public List<XcSales> getSalesByDateRange(String startDate, String endDate) {
		return xcSalesMapper.selectByDateRange(startDate, endDate);
	}
	
	@Override
	public boolean saveSalesWithProfit(XcSales xcSales) {
		// 计算销售金额
		BigDecimal totalAmount = xcSales.getPrice().multiply(new BigDecimal(xcSales.getQuantity()));
		xcSales.setTotalAmount(totalAmount);
		
		// 计算成本金额
		BigDecimal totalCost = xcSales.getCostPrice().multiply(new BigDecimal(xcSales.getQuantity()));
		xcSales.setTotalCost(totalCost);
		
		// 计算毛利
		BigDecimal profit = totalAmount.subtract(totalCost);
		xcSales.setProfit(profit);
		
		// 设置销售时间和日期
		Date now = new Date();
		xcSales.setSaleTime(now);
		xcSales.setSaleDate(now);
		
		return this.save(xcSales);
	}
}