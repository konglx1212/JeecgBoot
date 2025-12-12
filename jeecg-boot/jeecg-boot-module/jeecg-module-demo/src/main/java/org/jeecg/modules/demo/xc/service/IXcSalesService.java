package org.jeecg.modules.demo.xc.service;

import java.util.List;

import org.jeecg.modules.demo.xc.entity.XcSales;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 销售记录表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
public interface IXcSalesService extends IService<XcSales> {

	/**
	 * 获取指定日期的销售记录
	 * @param saleDate
	 * @return
	 */
	List<XcSales> getSalesByDate(String saleDate);
	
	/**
	 * 获取指定日期范围内的销售统计
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	List<XcSales> getSalesByDateRange(String startDate, String endDate);
	
	/**
	 * 保存销售记录并计算毛利
	 * @param xcSales
	 * @return
	 */
	boolean saveSalesWithProfit(XcSales xcSales);
}