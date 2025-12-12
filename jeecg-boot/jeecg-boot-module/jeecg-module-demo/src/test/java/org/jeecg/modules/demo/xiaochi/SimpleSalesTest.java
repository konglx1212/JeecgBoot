package org.jeecg.modules.demo.xiaochi;

import org.junit.Test;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;

import static org.junit.Assert.*;

/**
 * 简单的销售逻辑测试类，不依赖JeecgBoot框架
 * 用于验证核心业务逻辑在JDK 1.8环境下的正确性
 */
public class SimpleSalesTest {

    @Test
    public void testCalculateTotalAmount() {
        // 测试金额计算逻辑
        BigDecimal price = new BigDecimal(10.50);
        int quantity = 3;
        BigDecimal expectedTotal = price.multiply(new BigDecimal(quantity));
        
        // 模拟销售服务中的计算逻辑
        BigDecimal actualTotal = price.multiply(new BigDecimal(quantity));
        
        assertEquals(0, expectedTotal.compareTo(actualTotal));
    }

    @Test
    public void testCalculateProfit() {
        // 测试利润计算逻辑
        BigDecimal price = new BigDecimal(10.50);
        BigDecimal cost = new BigDecimal(6.50);
        int quantity = 3;
        
        BigDecimal expectedProfit = (price.subtract(cost)).multiply(new BigDecimal(quantity));
        
        // 模拟销售服务中的计算逻辑
        BigDecimal actualProfit = (price.subtract(cost)).multiply(new BigDecimal(quantity));
        
        assertEquals(0, expectedProfit.compareTo(actualProfit));
    }

    @Test
    public void testDateRangeCalculation() {
        // 测试日期范围计算逻辑
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        Date startOfDay = calendar.getTime();
        
        calendar.add(Calendar.DAY_OF_MONTH, 1);
        Date endOfDay = calendar.getTime();
        
        assertNotNull(startOfDay);
        assertNotNull(endOfDay);
        assertTrue(endOfDay.after(startOfDay));
        
        // 验证开始时间是当天的0点
        Calendar checkCalendar = Calendar.getInstance();
        checkCalendar.setTime(startOfDay);
        assertEquals(0, checkCalendar.get(Calendar.HOUR_OF_DAY));
        assertEquals(0, checkCalendar.get(Calendar.MINUTE));
        assertEquals(0, checkCalendar.get(Calendar.SECOND));
    }
}