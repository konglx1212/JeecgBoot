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
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @Description: 日报汇总表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
@Data
@TableName("xc_daily_summary")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class XcDailySummary implements Serializable {
    private static final long serialVersionUID = 1L;

	/**主键*/
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "主键")
    private java.lang.String id;
	/**汇总日期*/
	@DateTimeFormat(pattern="yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @Schema(description = "汇总日期")
    private java.util.Date summaryDate;
	/**总销售额*/
    @Schema(description = "总销售额")
    private java.math.BigDecimal totalSales;
	/**总成本*/
    @Schema(description = "总成本")
    private java.math.BigDecimal totalCost;
	/**总毛利*/
    @Schema(description = "总毛利")
    private java.math.BigDecimal totalProfit;
	/**销售笔数*/
    @Schema(description = "销售笔数")
    private java.lang.Integer transactionCount;
	/**总销量*/
    @Schema(description = "总销量")
    private java.lang.Integer totalQuantity;
	/**现金支付金额*/
    @Schema(description = "现金支付金额")
    private java.math.BigDecimal cashAmount;
	/**微信支付金额*/
    @Schema(description = "微信支付金额")
    private java.math.BigDecimal wechatAmount;
	/**支付宝支付金额*/
    @Schema(description = "支付宝支付金额")
    private java.math.BigDecimal alipayAmount;
	/**热销商品（JSON格式）*/
    @Schema(description = "热销商品（JSON格式）")
    private java.lang.String hotProducts;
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