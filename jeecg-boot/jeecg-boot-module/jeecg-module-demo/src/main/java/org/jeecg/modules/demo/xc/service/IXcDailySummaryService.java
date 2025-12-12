package org.jeecg.modules.demo.xc.service;

import java.util.List;

import org.jeecg.modules.demo.xc.entity.XcDailySummary;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 日报汇总表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
public interface IXcDailySummaryService extends IService<XcDailySummary> {

	/**
	 * 获取指定日期的汇总数据
	 * @param summaryDate
	 * @return
	 */
	XcDailySummary getDailySummaryByDate(String summaryDate);
	
	/**
	 * 获取日期范围内的汇总数据
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	List<XcDailySummary> getDailySummaryByDateRange(String startDate, String endDate);
	
	/**
	 * 生成指定日期的日报汇总
	 * @param summaryDate
	 * @return
	 */
	boolean generateDailySummary(String summaryDate);
}