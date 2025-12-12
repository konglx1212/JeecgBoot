package org.jeecg.modules.demo.xc.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @Description: 销售记录表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
@Data
@TableName("xc_sales")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class XcSales extends JeecgEntity implements Serializable {
    private static final long serialVersionUID = 1L;

	/**主键*/
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "主键")
    private java.lang.String id;
	/**商品ID*/
    @Schema(description = "商品ID")
    private java.lang.String goodsId;
	/**商品名称*/
    @Schema(description = "商品名称")
    private java.lang.String goodsName;
	/**单价*/
    @Schema(description = "单价")
    private java.math.BigDecimal price;
	/**成本价*/
    @Schema(description = "成本价")
    private java.math.BigDecimal costPrice;
	/**数量*/
    @Schema(description = "数量")
    private java.lang.Integer quantity;
	/**销售金额*/
    @Schema(description = "销售金额")
    private java.math.BigDecimal totalAmount;
	/**成本金额*/
    @Schema(description = "成本金额")
    private java.math.BigDecimal totalCost;
	/**毛利*/
    @Schema(description = "毛利")
    private java.math.BigDecimal profit;
	/**支付方式*/
    @Dict(dicCode = "payment_method")
    @Schema(description = "支付方式")
    private java.lang.String paymentMethod;
	/**销售日期*/
	@DateTimeFormat(pattern="yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @Schema(description = "销售日期")
    private java.util.Date saleDate;
	/**销售时间*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "销售时间")
    private java.util.Date saleTime;
	/**备注*/
    @Schema(description = "备注")
    private java.lang.String remark;
	/**机构编码*/
    @Schema(description = "机构编码")
    private java.lang.String sysOrgCode;
	/**租户ID*/
    @Schema(description = "租户ID")
    private java.lang.Integer tenantId;
}