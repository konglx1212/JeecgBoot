package org.jeecg.modules.demo.xiaochi.service.impl;

import org.jeecg.modules.demo.xiaochi.entity.XcDailySummary;
import org.jeecg.modules.demo.xiaochi.mapper.XcDailySummaryMapper;
import org.jeecg.modules.demo.xiaochi.service.IXcSalesService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class XcDailySummaryServiceImplTest {

    @Mock
    private XcDailySummaryMapper xcDailySummaryMapper;

    @Mock
    private IXcSalesService xcSalesService;

    @InjectMocks
    private XcDailySummaryServiceImpl xcDailySummaryService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetByDate() {
        // 准备测试数据
        Date testDate = new Date();
        XcDailySummary mockSummary = new XcDailySummary();
        mockSummary.setId("1");
        mockSummary.setSummaryDate(testDate);

        // 模拟Mapper行为
        when(xcDailySummaryMapper.selectByDate(testDate)).thenReturn(mockSummary);

        // 执行测试
        XcDailySummary result = xcDailySummaryService.getByDate(testDate);

        // 验证结果
        assertNotNull(result);
        assertEquals("1", result.getId());
        verify(xcDailySummaryMapper, times(1)).selectByDate(testDate);
    }

    @Test
    void testRegenerateSummary() {
        // 准备测试数据
        Date testDate = new Date();

        // 模拟Mapper和Service行为
        when(xcSalesService.generateDailySummary(testDate)).thenReturn(true);

        // 执行测试
        boolean result = xcDailySummaryService.regenerateSummary(testDate);

        // 验证结果
        assertTrue(result);
        verify(xcDailySummaryMapper, times(1)).delete(any());
        verify(xcSalesService, times(1)).generateDailySummary(testDate);
    }

    @Test
    void testRegenerateSummary_Failure() {
        // 准备测试数据
        Date testDate = new Date();

        // 模拟Mapper和Service行为
        when(xcSalesService.generateDailySummary(testDate)).thenReturn(false);

        // 执行测试
        boolean result = xcDailySummaryService.regenerateSummary(testDate);

        // 验证结果
        assertFalse(result);
        verify(xcDailySummaryMapper, times(1)).delete(any());
        verify(xcSalesService, times(1)).generateDailySummary(testDate);
    }
}
