package org.jeecg.modules.demo.xc.controller;

import java.util.Arrays;
import java.util.List;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.aspect.annotation.PermissionData;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.modules.demo.xc.entity.XcDailySummary;
import org.jeecg.modules.demo.xc.service.IXcDailySummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 日报汇总表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
@Slf4j
@Tag(name="日报汇总")
@RestController
@RequestMapping("/xc/xcDailySummary")
public class XcDailySummaryController extends JeecgController<XcDailySummary, IXcDailySummaryService> {
	@Autowired
	private IXcDailySummaryService xcDailySummaryService;
	
	/**
	 * 分页列表查询
	 *
	 * @param xcDailySummary
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@Operation(summary="获取日报汇总列表")
	@GetMapping(value = "/list")
	@PermissionData(pageComponent = "demo/xc/dailySummary/index")
	public Result<IPage<XcDailySummary>> queryPageList(XcDailySummary xcDailySummary,
											   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
											   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
											   HttpServletRequest req) {
		QueryWrapper<XcDailySummary> queryWrapper = QueryGenerator.initQueryWrapper(xcDailySummary, req.getParameterMap());
		Page<XcDailySummary> page = new Page<XcDailySummary>(pageNo, pageSize);
		IPage<XcDailySummary> pageList = xcDailySummaryService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 * 获取指定日期的日报汇总
	 *
	 * @param summaryDate
	 * @return
	 */
	@Operation(summary="获取指定日期的日报汇总")
	@GetMapping(value = "/byDate")
	public Result<XcDailySummary> getDailySummaryByDate(@Parameter(name="summaryDate",description="汇总日期",required=true) @RequestParam(name="summaryDate",required=true) String summaryDate) {
		XcDailySummary summary = xcDailySummaryService.getDailySummaryByDate(summaryDate);
		if (summary == null) {
			return Result.error("未找到对应日期的汇总数据");
		}
		return Result.OK(summary);
	}
	
	/**
	 * 生成指定日期的日报汇总
	 *
	 * @param summaryDate
	 * @return
	 */
	@AutoLog(value = "生成日报汇总")
	@Operation(summary="生成日报汇总")
	//@RequiresPermissions("xc:xc_daily_summary:generate")
	@PostMapping(value = "/generate")
	public Result<String> generateDailySummary(@Parameter(name="summaryDate",description="汇总日期",required=true) @RequestParam(name="summaryDate",required=true) String summaryDate) {
		boolean success = xcDailySummaryService.generateDailySummary(summaryDate);
		if (success) {
			return Result.OK("日报汇总生成成功！");
		} else {
			return Result.error("日报汇总生成失败，可能该日期没有销售记录");
		}
	}
	
	/**
	 * 添加
	 *
	 * @param xcDailySummary
	 * @return
	 */
	@AutoLog(value = "添加日报汇总")
	@Operation(summary="添加日报汇总")
	//@RequiresPermissions("xc:xc_daily_summary:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody XcDailySummary xcDailySummary) {
		xcDailySummaryService.save(xcDailySummary);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param xcDailySummary
	 * @return
	 */
	@AutoLog(value = "编辑日报汇总")
	@Operation(summary="编辑日报汇总")
	//@RequiresPermissions("xc:xc_daily_summary:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody XcDailySummary xcDailySummary) {
		xcDailySummaryService.updateById(xcDailySummary);
		return Result.OK("编辑成功!");
	}
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "删除日报汇总")
	@Operation(summary="删除日报汇总")
	//@RequiresPermissions("xc:xc_daily_summary:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@Parameter(name="id",description="主键ID", required=true) @RequestParam(name="id",required=true) String id) {
		xcDailySummaryService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "批量删除日报汇总")
	@Operation(summary="批量删除日报汇总")
	//@RequiresPermissions("xc:xc_daily_summary:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@Parameter(name="ids",description="主键ID列表", required=true) @RequestParam(name="ids",required=true) String ids) {
		List<String> list = Arrays.asList(ids.split(","));
		xcDailySummaryService.removeByIds(list);
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@Operation(summary="通过ID查询日报汇总")
	@GetMapping(value = "/queryById")
	public Result<XcDailySummary> queryById(@Parameter(name="id",description="主键ID",required=true) @RequestParam(name="id",required=true) String id) {
		XcDailySummary xcDailySummary = xcDailySummaryService.getById(id);
		if(xcDailySummary==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(xcDailySummary);
	}

	/**
	 * 导出excel
	 *
	 * @param request
	 * @param xcDailySummary
	 */
	@RequestMapping(value = "/exportXls")
	@PermissionData(pageComponent = "demo/xc/dailySummary/index")
	public ModelAndView exportXls(HttpServletRequest request, XcDailySummary xcDailySummary) {
		return super.exportXls(request, xcDailySummary, XcDailySummary.class, "日报汇总表");
	}

	/**
	 * 通过excel导入数据
	 *
	 * @param request
	 * @param response
	 * @return
	 */
	@RequestMapping(value = "/importExcel", method = RequestMethod.POST)
	public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
		return super.importExcel(request, response, XcDailySummary.class);
	}

}