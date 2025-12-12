package org.jeecg.modules.demo.xiaochi.mapper;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.jeecg.modules.demo.xiaochi.entity.XcSales;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 小吃店销售记录表
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version:V1.0
 */
public interface XcSalesMapper extends BaseMapper<XcSales> {
    
    /**
     * 根据日期统计销售数据
     * @param date 统计日期
     * @return 销售统计结果
     */
    Map<String, Object> getDaySummary(Date date);
    
    /**
     * 获取指定日期的热销商品
     * @param date 统计日期
     * @return 热销商品名称
     */
    String getBestSellingGoods(Date date);
    
    /**
     * 查询指定日期范围内的销售记录
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 销售记录列表
     */
    List<XcSales> selectByDateRange(Date startDate, Date endDate);
}
