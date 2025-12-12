package org.jeecg.modules.demo.xc.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 商品表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description="商品表")
@TableName("xc_goods")
public class XcGoods extends JeecgEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	
	/**商品名称*/
	@Excel(name = "商品名称", width = 15)
	@Schema(description = "商品名称")
	private java.lang.String goodsName;
	
	/**销售单价*/
	@Excel(name = "销售单价", width = 15, type = 4)
	@Schema(description = "销售单价")
	private BigDecimal price;
	
	/**成本价*/
	@Excel(name = "成本价", width = 15, type = 4)
	@Schema(description = "成本价")
	private BigDecimal costPrice;
	
	/**单位*/
	@Excel(name = "单位", width = 15)
	@Schema(description = "单位")
	private java.lang.String unit;
	
	/**商品分类*/
	@Excel(name = "商品分类", width = 15)
	@Schema(description = "商品分类")
	private java.lang.String category;
	
	/**分类ID*/
	@Schema(description = "分类ID")
	private java.lang.String categoryId;
	
	/**状态（1启用 0禁用）*/
	@Excel(name = "状态", width = 15, dicCode = "xc_goods_status")
	@Schema(description = "状态")
	private java.lang.Integer status;
	
	/**所属部门*/
	@Schema(description = "所属部门")
	private java.lang.String sysOrgCode;
}