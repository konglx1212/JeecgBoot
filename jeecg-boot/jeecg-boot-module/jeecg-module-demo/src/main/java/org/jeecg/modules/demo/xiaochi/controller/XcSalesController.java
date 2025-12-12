package org.jeecg.modules.demo.xiaochi.controller;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.PermissionData;
import org.jeecg.modules.demo.xiaochi.entity.XcSales;
import org.jeecg.modules.demo.xiaochi.service.IXcSalesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 小吃店销售记录表
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version:V1.0
 */
@Slf4j
@RestController
@RequestMapping("/xiaochi/xcSales")
@Tag(name="小吃店销售记录表接口")
@PermissionData(pageComponent = "demo/xiaochi/XcSalesList")
public class XcSalesController {
    @Autowired
    private IXcSalesService xcSalesService;

    /**
     * 分页列表查询
     *
     * @param xcSales
     * @param pageNo
     * @param pageSize
     * @return
     */
    @Operation(summary="小吃店销售记录表-分页列表查询", description="小吃店销售记录表-分页列表查询")
    @RequestMapping(value = "/list")
    public Result<IPage<XcSales>> queryPageList(XcSales xcSales,
                                  @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
                                  @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
                                  HttpServletRequest req) {
        QueryWrapper<XcSales> queryWrapper = new QueryWrapper<XcSales>(xcSales);
        // 排序逻辑
        queryWrapper.orderByDesc("sale_time");
        Page<XcSales> page = new Page<XcSales>(pageNo, pageSize);
        IPage<XcSales> pageList = xcSalesService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 创建销售记录（包含自动计算）
     *
     * @param xcSales
     * @return
     */
    @Operation(summary="小吃店销售记录表-创建销售记录", description="小吃店销售记录表-创建销售记录")
    @RequestMapping(value = "/createSales")
    public Result<String> createSales(@RequestBody XcSales xcSales) {
        boolean result = xcSalesService.createSales(xcSales);
        if (result) {
            return Result.OK("销售记录创建成功！");
        } else {
            return Result.error("销售记录创建失败！");
        }
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @Operation(summary="小吃店销售记录表-通过id删除", description="小吃店销售记录表-通过id删除")
    @RequestMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name="id", required=true) String id) {
        xcSalesService.removeById(id);
        return Result.OK("删除成功！");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @Operation(summary="小吃店销售记录表-批量删除", description="小吃店销售记录表-批量删除")
    @RequestMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name="ids", required=true) String ids) {
        this.xcSalesService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @Operation(summary="小吃店销售记录表-通过id查询", description="小吃店销售记录表-通过id查询")
    @RequestMapping(value = "/queryById")
    public Result<XcSales> queryById(@RequestParam(name="id", required=true) String id) {
        XcSales xcSales = xcSalesService.getById(id);
        if(xcSales==null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(xcSales);
    }
    
    /**
     * 生成日报汇总
     * @param date 汇总日期
     * @return
     */
    @Operation(summary="生成日报汇总", description="生成日报汇总")
    @RequestMapping(value = "/generateSummary")
    public Result<String> generateSummary(@RequestParam(name="date", required=true) String date) {
        try {
            // 转换日期格式
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date summaryDate = sdf.parse(date);
            
            boolean result = xcSalesService.generateDailySummary(summaryDate);
            if (result) {
                return Result.OK("日报汇总生成成功！");
            } else {
                return Result.error("日报汇总生成失败！");
            }
        } catch (Exception e) {
            log.error("生成日报汇总失败", e);
            return Result.error("生成日报汇总失败：" + e.getMessage());
        }
    }
    
    /**
     * 查询今日销售记录
     * @return
     */
    @Operation(summary="查询今日销售记录", description="查询今日销售记录")
    @RequestMapping(value = "/todaySales")
    public Result<List<XcSales>> todaySales() {
        QueryWrapper<XcSales> queryWrapper = new QueryWrapper<XcSales>();
        // 获取今天的日期范围
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        Date startOfDay = calendar.getTime();
        
        calendar.add(Calendar.DAY_OF_MONTH, 1);
        Date endOfDay = calendar.getTime();
        
        queryWrapper.ge("sale_time", startOfDay);
        queryWrapper.lt("sale_time", endOfDay);
        queryWrapper.orderByDesc("sale_time");
        
        List<XcSales> salesList = xcSalesService.list(queryWrapper);
        return Result.OK(salesList);
    }
}
