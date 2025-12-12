package org.jeecg.modules.demo.xc.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.demo.xc.entity.XcDailySummary;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 日报汇总表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
public interface XcDailySummaryMapper extends BaseMapper<XcDailySummary> {

	/**
	 * 获取指定日期的汇总数据
	 * @param summaryDate
	 * @return
	 */
	XcDailySummary selectBySummaryDate(@Param("summaryDate") String summaryDate);
	
	/**
	 * 获取日期范围内的汇总数据
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	List<XcDailySummary> selectByDateRange(@Param("startDate") String startDate, @Param("endDate") String endDate);
}