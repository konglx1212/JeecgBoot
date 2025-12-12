package org.jeecg.modules.demo.xiaochi.controller;

import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.demo.xiaochi.entity.XcGoods;
import org.jeecg.modules.demo.xiaochi.service.IXcGoodsService;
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
 * @Description: 小吃店商品表
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version:V1.0
 */
@Slf4j
@RestController
@RequestMapping("/xiaochi/xcGoods")
@Tag(name="小吃店商品表接口")
public class XcGoodsController {
    @Autowired
    private IXcGoodsService xcGoodsService;

    /**
     * 分页列表查询
     *
     * @param xcGoods
     * @param pageNo
     * @param pageSize
     * @return
     */
    @Operation(summary="小吃店商品表-分页列表查询", description="小吃店商品表-分页列表查询")
    @RequestMapping(value = "/list")
    public Result<IPage<XcGoods>> queryPageList(XcGoods xcGoods,
                                  @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
                                  @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
                                  HttpServletRequest req) {
        QueryWrapper<XcGoods> queryWrapper = new QueryWrapper<XcGoods>(xcGoods);
        // 排序逻辑
        queryWrapper.orderByDesc("create_time");
        Page<XcGoods> page = new Page<XcGoods>(pageNo, pageSize);
        IPage<XcGoods> pageList = xcGoodsService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param xcGoods
     * @return
     */
    @Operation(summary="小吃店商品表-添加", description="小吃店商品表-添加")
    @RequestMapping(value = "/add")
    public Result<String> add(@RequestBody XcGoods xcGoods) {
        xcGoodsService.save(xcGoods);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param xcGoods
     * @return
     */
    @Operation(summary="小吃店商品表-编辑", description="小吃店商品表-编辑")
    @RequestMapping(value = "/edit")
    public Result<String> edit(@RequestBody XcGoods xcGoods) {
        xcGoodsService.updateById(xcGoods);
        return Result.OK("编辑成功！");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @Operation(summary="小吃店商品表-通过id删除", description="小吃店商品表-通过id删除")
    @RequestMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name="id", required=true) String id) {
        xcGoodsService.removeById(id);
        return Result.OK("删除成功！");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @Operation(summary="小吃店商品表-批量删除", description="小吃店商品表-批量删除")
    @RequestMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name="ids", required=true) String ids) {
        this.xcGoodsService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @Operation(summary="小吃店商品表-通过id查询", description="小吃店商品表-通过id查询")
    @RequestMapping(value = "/queryById")
    public Result<XcGoods> queryById(@RequestParam(name="id", required=true) String id) {
        XcGoods xcGoods = xcGoodsService.getById(id);
        if(xcGoods==null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(xcGoods);
    }
    
    /**
     * 获取所有商品列表（用于下拉选择）
     * @return
     */
    @Operation(summary="获取所有商品列表", description="获取所有商品列表")
    @RequestMapping(value = "/getAllGoods")
    public Result<List<XcGoods>> getAllGoods() {
        List<XcGoods> goodsList = xcGoodsService.list();
        return Result.OK(goodsList);
    }
}
