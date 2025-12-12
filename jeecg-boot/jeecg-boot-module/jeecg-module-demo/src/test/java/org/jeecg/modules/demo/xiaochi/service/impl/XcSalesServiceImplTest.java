package org.jeecg.modules.demo.xiaochi.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.jeecg.modules.demo.xiaochi.entity.XcDailySummary;
import org.jeecg.modules.demo.xiaochi.entity.XcSales;
import org.jeecg.modules.demo.xiaochi.mapper.XcDailySummaryMapper;
import org.jeecg.modules.demo.xiaochi.mapper.XcSalesMapper;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class XcSalesServiceImplTest {

    @Mock
    private XcSalesMapper xcSalesMapper;

    @Mock
    private XcDailySummaryMapper xcDailySummaryMapper;

    @InjectMocks
    private XcSalesServiceImpl xcSalesService;

    @BeforeEach
    public void setUp() {
        // 初始化测试环境
    }

    @Test
    public void testCreateSales() {
        XcSales sales = new XcSales();
        sales.setGoodsId("1");
        sales.setGoodsName("测试商品");
        sales.setPrice(new BigDecimal(10.00));
        sales.setCost(new BigDecimal(5.00));
        sales.setQuantity(2);
        
        when(xcSalesMapper.insert(any(XcSales.class))).thenReturn(1);
        
        xcSalesService.createSales(sales);
        
        verify(xcSalesMapper).insert(any(XcSales.class));
        assertNotNull(sales.getTotalAmount());
        assertNotNull(sales.getProfit());
        assertEquals(new BigDecimal(20.00), sales.getTotalAmount());
        assertEquals(new BigDecimal(10.00), sales.getProfit());
    }

    @Test
    public void testGenerateDailySummary() {
        // 准备测试数据
        Date today = new Date();
        Map<String, Object> mockSummaryData = new HashMap<>();
        mockSummaryData.put("totalSales", "100.00");
        mockSummaryData.put("totalProfit", "50.00");
        mockSummaryData.put("totalCount", 10);
        
        when(xcSalesMapper.selectSummaryByDate(any(Date.class), any(Date.class))).thenReturn(mockSummaryData);
        
        // 准备热销商品数据
        List<Map<String, Object>> mockBestSellingGoods = new ArrayList<>();
        Map<String, Object> goods1 = new HashMap<>();
        goods1.put("goodsName", "热销商品1");
        goods1.put("totalCount", 5);
        mockBestSellingGoods.add(goods1);
        
        when(xcSalesMapper.selectTopSellingGoods(any(Date.class), any(Date.class), anyInt())).thenReturn(mockBestSellingGoods);
        when(xcDailySummaryMapper.selectByDate(any(Date.class))).thenReturn(null); // 假设不存在现有记录
        when(xcDailySummaryMapper.insert(any(XcDailySummary.class))).thenReturn(1);
        
        // 执行测试
        xcSalesService.generateDailySummary(today);
        
        // 验证调用
        verify(xcSalesMapper).selectSummaryByDate(any(Date.class), any(Date.class));
        verify(xcSalesMapper).selectTopSellingGoods(any(Date.class), any(Date.class), anyInt());
        verify(xcDailySummaryMapper).selectByDate(any(Date.class));
        verify(xcDailySummaryMapper).insert(any(XcDailySummary.class));
    }
}
