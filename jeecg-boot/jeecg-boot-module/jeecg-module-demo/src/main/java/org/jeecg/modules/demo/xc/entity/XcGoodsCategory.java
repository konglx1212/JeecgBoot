package org.jeecg.modules.demo.xc.entity;

import java.io.Serializable;

import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 商品分类表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description="商品分类表")
@TableName("xc_goods_category")
public class XcGoodsCategory extends JeecgEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	
	/**分类名称*/
	@Excel(name = "分类名称", width = 15)
	@Schema(description = "分类名称")
	private java.lang.String categoryName;
	
	/**分类编码*/
	@Excel(name = "分类编码", width = 15)
	@Schema(description = "分类编码")
	private java.lang.String categoryCode;
	
	/**状态（1启用 0禁用）*/
	@Excel(name = "状态", width = 15, dicCode = "xc_goods_status")
	@Schema(description = "状态")
	private java.lang.Integer status;
	
	/**所属部门*/
	@Schema(description = "所属部门")
	private java.lang.String sysOrgCode;
}