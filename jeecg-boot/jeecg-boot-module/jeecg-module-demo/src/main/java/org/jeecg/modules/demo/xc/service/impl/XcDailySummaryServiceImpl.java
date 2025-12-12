package org.jeecg.modules.demo.xc.service.impl;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jeecg.modules.demo.xc.entity.XcDailySummary;
import org.jeecg.modules.demo.xc.entity.XcSales;
import org.jeecg.modules.demo.xc.mapper.XcDailySummaryMapper;
import org.jeecg.modules.demo.xc.service.IXcDailySummaryService;
import org.jeecg.modules.demo.xc.service.IXcSalesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 日报汇总表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
@Service
@Slf4j
public class XcDailySummaryServiceImpl extends ServiceImpl<XcDailySummaryMapper, XcDailySummary> implements IXcDailySummaryService {

	@Autowired
	private XcDailySummaryMapper xcDailySummaryMapper;
	
	@Autowired
	private IXcSalesService xcSalesService;
	
	@Override
	public XcDailySummary getDailySummaryByDate(String summaryDate) {
		return xcDailySummaryMapper.selectBySummaryDate(summaryDate);
	}
	
	@Override
	public List<XcDailySummary> getDailySummaryByDateRange(String startDate, String endDate) {
		return xcDailySummaryMapper.selectByDateRange(startDate, endDate);
	}
	
	@Override
	public boolean generateDailySummary(String summaryDate) {
		try {
			// 获取指定日期的销售记录
			List<XcSales> salesList = xcSalesService.getSalesByDate(summaryDate);
			
			if (salesList.isEmpty()) {
				return false;
			}
			
			// 计算汇总数据
			BigDecimal totalSales = BigDecimal.ZERO;
			BigDecimal totalCost = BigDecimal.ZERO;
			BigDecimal totalProfit = BigDecimal.ZERO;
			int transactionCount = 0;
			int totalQuantity = 0;
			BigDecimal cashAmount = BigDecimal.ZERO;
			BigDecimal wechatAmount = BigDecimal.ZERO;
			BigDecimal alipayAmount = BigDecimal.ZERO;
			
			// 统计热销商品
			Map<String, Integer> productSalesMap = new HashMap<>();
			
			for (XcSales sale : salesList) {
				totalSales = totalSales.add(sale.getTotalAmount());
				totalCost = totalCost.add(sale.getTotalCost());
				totalProfit = totalProfit.add(sale.getProfit());
				transactionCount++;
				totalQuantity += sale.getQuantity();
				
				// 按支付方式统计
				String paymentMethod = sale.getPaymentMethod();
				if ("cash".equals(paymentMethod)) {
					cashAmount = cashAmount.add(sale.getTotalAmount());
				} else if ("wechat".equals(paymentMethod)) {
					wechatAmount = wechatAmount.add(sale.getTotalAmount());
				} else if ("alipay".equals(paymentMethod)) {
					alipayAmount = alipayAmount.add(sale.getTotalAmount());
				}
				
				// 统计商品销量
				String goodsName = sale.getGoodsName();
				productSalesMap.put(goodsName, productSalesMap.getOrDefault(goodsName, 0) + sale.getQuantity());
			}
			
			// 构建热销商品JSON
			StringBuilder hotProductsBuilder = new StringBuilder("[");
			boolean first = true;
			for (Map.Entry<String, Integer> entry : productSalesMap.entrySet()) {
				if (!first) {
					hotProductsBuilder.append(",");
				}
				hotProductsBuilder.append("{\"product\":\"").append(entry.getKey())
					.append("\",\"quantity\":").append(entry.getValue()).append("}");
				first = false;
			}
			hotProductsBuilder.append("]");
			
			// 创建或更新日报汇总
			XcDailySummary summary = new XcDailySummary();
			summary.setSummaryDate(new SimpleDateFormat("yyyy-MM-dd").parse(summaryDate));
			summary.setTotalSales(totalSales);
			summary.setTotalCost(totalCost);
			summary.setTotalProfit(totalProfit);
			summary.setTransactionCount(transactionCount);
			summary.setTotalQuantity(totalQuantity);
			summary.setCashAmount(cashAmount);
			summary.setWechatAmount(wechatAmount);
			summary.setAlipayAmount(alipayAmount);
			summary.setHotProducts(hotProductsBuilder.toString());
			summary.setRemark("自动生成");
			
			// 检查是否已存在该日期的汇总
			XcDailySummary existingSummary = this.getDailySummaryByDate(summaryDate);
			if (existingSummary != null) {
				summary.setId(existingSummary.getId());
				return this.updateById(summary);
			} else {
				return this.save(summary);
			}
			
		} catch (Exception e) {
			log.error("生成日报汇总失败", e);
			return false;
		}
	}
}