package org.jeecg.modules.demo.xiaochi.service;

import java.util.Date;

import org.jeecg.modules.demo.xiaochi.entity.XcSales;
import org.jeecg.common.system.base.service.JeecgService;

/**
 * @Description: 小吃店销售记录表
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version:V1.0
 */
public interface IXcSalesService extends JeecgService<XcSales> {
    
    /**
     * 创建销售记录
     * @param xcSales 销售记录
     * @return 是否成功
     */
    boolean createSales(XcSales xcSales);
    
    /**
     * 生成日报汇总
     * @param date 汇总日期
     * @return 是否成功
     */
    boolean generateDailySummary(Date date);
}
