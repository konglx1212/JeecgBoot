package org.jeecg.modules.demo.xc.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.demo.xc.entity.XcSales;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 销售记录表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
public interface XcSalesMapper extends BaseMapper<XcSales> {

	/**
	 * 获取指定日期的销售记录
	 * @param saleDate
	 * @return
	 */
	List<XcSales> selectBySaleDate(@Param("saleDate") String saleDate);
	
	/**
	 * 获取指定日期范围内的销售统计
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	List<XcSales> selectByDateRange(@Param("startDate") String startDate, @Param("endDate") String endDate);
}