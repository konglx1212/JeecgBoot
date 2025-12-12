package org.jeecg.modules.demo.xiaochi.controller;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.PermissionData;
import org.jeecg.modules.demo.xiaochi.entity.XcDailySummary;
import org.jeecg.modules.demo.xiaochi.service.IXcDailySummaryService;
import org.springframework.beans.factory.annotation.Autowired;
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
 * @Description: 小吃店日报汇总表
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version:V1.0
 */
@Slf4j
@RestController
@RequestMapping("/xiaochi/xcDailySummary")
@Tag(name="小吃店日报汇总表接口")
@PermissionData(pageComponent = "demo/xiaochi/XcDailySummaryList")
public class XcDailySummaryController {
    @Autowired
    private IXcDailySummaryService xcDailySummaryService;

    /**
     * 分页列表查询
     *
     * @param xcDailySummary
     * @param pageNo
     * @param pageSize
     * @return
     */
    @Operation(summary="小吃店日报汇总表-分页列表查询", description="小吃店日报汇总表-分页列表查询")
    @RequestMapping(value = "/list")
    public Result<IPage<XcDailySummary>> queryPageList(XcDailySummary xcDailySummary,
                                  @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
                                  @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
                                  HttpServletRequest req) {
        QueryWrapper<XcDailySummary> queryWrapper = new QueryWrapper<XcDailySummary>(xcDailySummary);
        // 排序逻辑
        queryWrapper.orderByDesc("summary_date");
        Page<XcDailySummary> page = new Page<XcDailySummary>(pageNo, pageSize);
        IPage<XcDailySummary> pageList = xcDailySummaryService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @Operation(summary="小吃店日报汇总表-通过id删除", description="小吃店日报汇总表-通过id删除")
    @RequestMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name="id", required=true) String id) {
        xcDailySummaryService.removeById(id);
        return Result.OK("删除成功！");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @Operation(summary="小吃店日报汇总表-批量删除", description="小吃店日报汇总表-批量删除")
    @RequestMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name="ids", required=true) String ids) {
        this.xcDailySummaryService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @Operation(summary="小吃店日报汇总表-通过id查询", description="小吃店日报汇总表-通过id查询")
    @RequestMapping(value = "/queryById")
    public Result<XcDailySummary> queryById(@RequestParam(name="id", required=true) String id) {
        XcDailySummary xcDailySummary = xcDailySummaryService.getById(id);
        if(xcDailySummary==null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(xcDailySummary);
    }
    
    /**
     * 根据日期查询汇总记录
     * @param date 汇总日期
     * @return
     */
    @Operation(summary="根据日期查询汇总记录", description="根据日期查询汇总记录")
    @RequestMapping(value = "/getByDate")
    public Result<XcDailySummary> getByDate(@RequestParam(name="date", required=true) String date) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date summaryDate = sdf.parse(date);
            
            XcDailySummary summary = xcDailySummaryService.getByDate(summaryDate);
            if (summary != null) {
                return Result.OK(summary);
            } else {
                return Result.error("未找到该日期的汇总记录");
            }
        } catch (Exception e) {
            log.error("查询汇总记录失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }
    
    /**
     * 重新生成指定日期的汇总
     * @param date 汇总日期
     * @return
     */
    @Operation(summary="重新生成指定日期的汇总", description="重新生成指定日期的汇总")
    @RequestMapping(value = "/regenerateSummary")
    public Result<String> regenerateSummary(@RequestParam(name="date", required=true) String date) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date summaryDate = sdf.parse(date);
            
            boolean result = xcDailySummaryService.regenerateSummary(summaryDate);
            if (result) {
                return Result.OK("汇总重新生成成功！");
            } else {
                return Result.error("汇总重新生成失败！");
            }
        } catch (Exception e) {
            log.error("重新生成汇总失败", e);
            return Result.error("重新生成汇总失败：" + e.getMessage());
        }
    }
}
