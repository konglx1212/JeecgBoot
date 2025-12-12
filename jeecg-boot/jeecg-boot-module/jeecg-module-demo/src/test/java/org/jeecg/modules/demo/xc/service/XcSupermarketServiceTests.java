package org.jeecg.modules.demo.xc.service;

import org.jeecg.modules.demo.xc.entity.XcGoods;
import org.jeecg.modules.demo.xc.entity.XcGoodsCategory;
import org.jeecg.modules.demo.xc.entity.XcSales;
import org.jeecg.modules.demo.xc.entity.XcDailySummary;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = org.jeecg.JeecgDemoTestApplication.class)
@ActiveProfiles("test")
public class XcSupermarketServiceTests {

    @Autowired
    private IXcGoodsService xcGoodsService;

    @Autowired
    private IXcGoodsCategoryService xcGoodsCategoryService;

    @Autowired
    private IXcSalesService xcSalesService;

    @Autowired
    private IXcDailySummaryService xcDailySummaryService;

    @Test
    void testGoodsCRUD() {
        // 创建测试商品分类
        XcGoodsCategory category = new XcGoodsCategory();
        category.setCategoryName("测试分类");
        category.setCategoryCode("TEST_CAT");
        category.setStatus(1);
        boolean categorySaved = xcGoodsCategoryService.save(category);
        assertTrue(categorySaved);

        // 创建测试商品
        XcGoods goods = new XcGoods();
        goods.setGoodsName("测试商品");
        goods.setCategoryId(category.getId());
        goods.setPrice(new BigDecimal("10.00"));
        goods.setCostPrice(new BigDecimal("8.00"));
        goods.setUnit("个");
        goods.setStatus(1);
        boolean goodsSaved = xcGoodsService.save(goods);
        assertTrue(goodsSaved);

        // 查询商品
        XcGoods foundGoods = xcGoodsService.getById(goods.getId());
        assertNotNull(foundGoods);
        assertEquals("测试商品", foundGoods.getGoodsName());

        // 更新商品
        foundGoods.setPrice(new BigDecimal("12.00"));
        boolean updated = xcGoodsService.updateById(foundGoods);
        assertTrue(updated);

        // 删除商品
        boolean deleted = xcGoodsService.removeById(goods.getId());
        assertTrue(deleted);

        // 删除分类
        boolean categoryDeleted = xcGoodsCategoryService.removeById(category.getId());
        assertTrue(categoryDeleted);
    }

    @Test
    void testSalesWithProfitCalculation() {
        // 创建测试商品
        XcGoods goods = new XcGoods();
        goods.setGoodsName("测试商品");
        goods.setPrice(new BigDecimal("10.00"));
        goods.setCostPrice(new BigDecimal("8.00"));
        goods.setUnit("个");
        goods.setStatus(1);
        xcGoodsService.save(goods);

        // 创建销售记录
        XcSales sales = new XcSales();
        sales.setGoodsId(goods.getId());
        sales.setGoodsName(goods.getGoodsName());
        sales.setQuantity(5);
        sales.setPrice(goods.getPrice());
        sales.setCostPrice(goods.getCostPrice());
        sales.setTotalAmount(new BigDecimal("50.00"));
        sales.setTotalCost(new BigDecimal("40.00"));
        sales.setProfit(new BigDecimal("10.00"));
        sales.setPaymentMethod("cash");
        sales.setSaleDate(new Date());
        boolean saved = xcSalesService.save(sales);
        assertTrue(saved);

        // 验证利润计算
        assertEquals(new BigDecimal("10.00"), sales.getProfit());

        // 清理数据
        xcSalesService.removeById(sales.getId());
        xcGoodsService.removeById(goods.getId());
    }

    @Test
    void testDailySummaryGeneration() throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String testDate = sdf.format(new Date());

        // 创建测试商品
        XcGoods goods = new XcGoods();
        goods.setGoodsName("测试商品");
        goods.setPrice(new BigDecimal("10.00"));
        goods.setCostPrice(new BigDecimal("8.00"));
        goods.setUnit("个");
        goods.setStatus(1);
        xcGoodsService.save(goods);

        // 创建销售记录
        XcSales sales = new XcSales();
        sales.setGoodsId(goods.getId());
        sales.setGoodsName(goods.getGoodsName());
        sales.setQuantity(5);
        sales.setPrice(goods.getPrice());
        sales.setCostPrice(goods.getCostPrice());
        sales.setTotalAmount(new BigDecimal("50.00"));
        sales.setTotalCost(new BigDecimal("40.00"));
        sales.setProfit(new BigDecimal("10.00"));
        sales.setPaymentMethod("cash");
        sales.setSaleDate(sdf.parse(testDate));
        xcSalesService.save(sales);

        // 生成日报汇总
        boolean generated = xcDailySummaryService.generateDailySummary(testDate);
        assertTrue(generated);

        // 验证日报汇总数据
        XcDailySummary summary = xcDailySummaryService.getDailySummaryByDate(testDate);
        assertNotNull(summary);
        assertEquals(new BigDecimal("50.00"), summary.getTotalSales());
        assertEquals(new BigDecimal("40.00"), summary.getTotalCost());
        assertEquals(new BigDecimal("10.00"), summary.getTotalProfit());
        assertEquals(1, summary.getTransactionCount());
        assertEquals(5, summary.getTotalQuantity());

        // 清理数据
        xcDailySummaryService.removeById(summary.getId());
        xcSalesService.removeById(sales.getId());
        xcGoodsService.removeById(goods.getId());
    }

    @Test
    void testGetActiveGoods() {
        // 创建测试商品
        XcGoods goods1 = new XcGoods();
        goods1.setGoodsName("启用商品");
        goods1.setPrice(new BigDecimal("10.00"));
        goods1.setCostPrice(new BigDecimal("8.00"));
        goods1.setUnit("个");
        goods1.setStatus(1);
        xcGoodsService.save(goods1);

        XcGoods goods2 = new XcGoods();
        goods2.setGoodsName("禁用商品");
        goods2.setPrice(new BigDecimal("15.00"));
        goods2.setCostPrice(new BigDecimal("12.00"));
        goods2.setUnit("个");
        goods2.setStatus(0);
        xcGoodsService.save(goods2);

        // 获取启用商品列表
        List<XcGoods> activeGoods = xcGoodsService.getActiveGoods();
        assertNotNull(activeGoods);
        assertTrue(activeGoods.stream().anyMatch(g -> "启用商品".equals(g.getGoodsName())));
        assertFalse(activeGoods.stream().anyMatch(g -> "禁用商品".equals(g.getGoodsName())));

        // 清理数据
        xcGoodsService.removeById(goods1.getId());
        xcGoodsService.removeById(goods2.getId());
    }
}