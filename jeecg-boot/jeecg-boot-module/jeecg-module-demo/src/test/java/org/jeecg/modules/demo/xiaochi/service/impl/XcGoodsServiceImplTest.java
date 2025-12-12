package org.jeecg.modules.demo.xiaochi.service.impl;

import org.jeecg.modules.demo.xiaochi.entity.XcGoods;
import org.jeecg.modules.demo.xiaochi.mapper.XcGoodsMapper;
import org.jeecg.modules.demo.xiaochi.service.IXcGoodsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class XcGoodsServiceImplTest {

    @Mock
    private XcGoodsMapper xcGoodsMapper;

    @InjectMocks
    private XcGoodsServiceImpl xcGoodsService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testQueryPageList() {
        // 准备测试数据
        List<XcGoods> mockGoodsList = new ArrayList<>();
        XcGoods goods1 = new XcGoods();
        goods1.setId("1");
        goods1.setGoodsName("测试商品1");
        goods1.setPrice(new BigDecimal(10.00));
        goods1.setCostPrice(new BigDecimal(5.00));
        mockGoodsList.add(goods1);
        
        XcGoods goods2 = new XcGoods();
        goods2.setId("2");
        goods2.setGoodsName("测试商品2");
        goods2.setPrice(new BigDecimal(20.00));
        goods2.setCostPrice(new BigDecimal(10.00));
        mockGoodsList.add(goods2);

        // 模拟Mapper行为
        when(xcGoodsMapper.selectList(any())).thenReturn(mockGoodsList);

        // 执行测试
        Page<XcGoods> page = new Page<>(1, 10);
        QueryWrapper<XcGoods> queryWrapper = new QueryWrapper<>();
        Page<XcGoods> resultPage = xcGoodsService.page(page, queryWrapper);

        // 验证结果
        assertNotNull(resultPage);
        assertEquals(2, resultPage.getRecords().size());
        verify(xcGoodsMapper, times(1)).selectList(any());
    }

    @Test
    void testSaveGoods() {
        // 准备测试数据
        XcGoods goods = new XcGoods();
        goods.setGoodsName("新商品");
        goods.setPrice(new BigDecimal(15.00));
        goods.setCostPrice(new BigDecimal(8.00));

        // 模拟Mapper行为
        when(xcGoodsMapper.insert(any(XcGoods.class))).thenReturn(1);

        // 执行测试
        boolean result = xcGoodsService.save(goods);

        // 验证结果
        assertTrue(result);
        verify(xcGoodsMapper, times(1)).insert(any(XcGoods.class));
    }
}
