package org.jeecg.modules.demo.xc.controller;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.aspect.annotation.PermissionData;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.modules.demo.xc.entity.XcSales;
import org.jeecg.modules.demo.xc.service.IXcSalesService;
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
 * @Description: 销售记录表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
@Slf4j
@Tag(name="销售记录")
@RestController
@RequestMapping("/xc/xcSales")
public class XcSalesController extends JeecgController<XcSales, IXcSalesService> {
	@Autowired
	private IXcSalesService xcSalesService;
	
	/**
	 * 分页列表查询
	 *
	 * @param xcSales
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@Operation(summary="获取销售记录列表")
	@GetMapping(value = "/list")
	@PermissionData(pageComponent = "demo/xc/sales/index")
	public Result<IPage<XcSales>> queryPageList(XcSales xcSales,
											   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
											   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
											   HttpServletRequest req) {
		QueryWrapper<XcSales> queryWrapper = QueryGenerator.initQueryWrapper(xcSales, req.getParameterMap());
		Page<XcSales> page = new Page<XcSales>(pageNo, pageSize);
		IPage<XcSales> pageList = xcSalesService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 * 获取指定日期的销售记录
	 *
	 * @param saleDate
	 * @return
	 */
	@Operation(summary="获取指定日期的销售记录")
	@GetMapping(value = "/byDate")
	public Result<List<XcSales>> getSalesByDate(@Parameter(name="saleDate",description="销售日期",required=true) @RequestParam(name="saleDate",required=true) String saleDate) {
		List<XcSales> salesList = xcSalesService.getSalesByDate(saleDate);
		return Result.OK(salesList);
	}
	
	/**
	 * 快速添加销售记录（移动端优化）
	 *
	 * @param xcSales
	 * @return
	 */
	@AutoLog(value = "添加销售记录")
	@Operation(summary="快速添加销售记录")
	//@RequiresPermissions("xc:xc_sales:add")
	@PostMapping(value = "/quickAdd")
	public Result<String> quickAdd(@RequestBody XcSales xcSales) {
		boolean success = xcSalesService.saveSalesWithProfit(xcSales);
		if (success) {
			return Result.OK("销售记录添加成功！");
		} else {
			return Result.error("销售记录添加失败！");
		}
	}
	
	/**
	 * 添加
	 *
	 * @param xcSales
	 * @return
	 */
	@AutoLog(value = "添加销售记录")
	@Operation(summary="添加销售记录")
	//@RequiresPermissions("xc:xc_sales:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody XcSales xcSales) {
		xcSalesService.save(xcSales);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param xcSales
	 * @return
	 */
	@AutoLog(value = "编辑销售记录")
	@Operation(summary="编辑销售记录")
	//@RequiresPermissions("xc:xc_sales:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody XcSales xcSales) {
		xcSalesService.updateById(xcSales);
		return Result.OK("编辑成功!");
	}
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "删除销售记录")
	@Operation(summary="删除销售记录")
	//@RequiresPermissions("xc:xc_sales:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@Parameter(name="id",description="主键ID", required=true) @RequestParam(name="id",required=true) String id) {
		xcSalesService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "批量删除销售记录")
	@Operation(summary="批量删除销售记录")
	//@RequiresPermissions("xc:xc_sales:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@Parameter(name="ids",description="主键ID列表", required=true) @RequestParam(name="ids",required=true) String ids) {
		List<String> list = Arrays.asList(ids.split(","));
		xcSalesService.removeByIds(list);
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@Operation(summary="通过ID查询销售记录")
	@GetMapping(value = "/queryById")
	public Result<XcSales> queryById(@Parameter(name="id",description="主键ID",required=true) @RequestParam(name="id",required=true) String id) {
		XcSales xcSales = xcSalesService.getById(id);
		if(xcSales==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(xcSales);
	}

	/**
	 * 导出excel
	 *
	 * @param request
	 * @param xcSales
	 */
	@RequestMapping(value = "/exportXls")
	@PermissionData(pageComponent = "demo/xc/sales/index")
	public ModelAndView exportXls(HttpServletRequest request, XcSales xcSales) {
		return super.exportXls(request, xcSales, XcSales.class, "销售记录表");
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
		return super.importExcel(request, response, XcSales.class);
	}

}