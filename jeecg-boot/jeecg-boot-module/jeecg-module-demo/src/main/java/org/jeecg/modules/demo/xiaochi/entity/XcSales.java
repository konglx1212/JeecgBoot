package org.jeecg.modules.demo.xiaochi.entity;

import java.io.Serializable;
import java.util.Date;

import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 小吃店销售记录表
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version:V1.0
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description="小吃店销售记录")
@TableName("xc_sales")
public class XcSales extends JeecgEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    
    /** 商品ID */
    @Schema(description = "商品ID")
    private java.lang.String goodsId;
    
    /** 商品名称 */
    @Excel(name="商品名称",width=20)
    @Schema(description = "商品名称")
    private java.lang.String goodsName;
    
    /** 销售单价 */
    @Excel(name="销售单价",width=15,type=4)
    @Schema(description = "销售单价", example = "0.00")
    private java.math.BigDecimal price;
    
    /** 成本价 */
    @Excel(name="成本价",width=15,type=4)
    @Schema(description = "成本价", example = "0.00")
    private java.math.BigDecimal costPrice;
    
    /** 销售数量 */
    @Excel(name="销售数量",width=10,type=1)
    @Schema(description = "销售数量", example = "0")
    private java.lang.Integer quantity;
    
    /** 销售总额 */
    @Excel(name="销售总额",width=15,type=4)
    @Schema(description = "销售总额", example = "0.00")
    private java.math.BigDecimal totalAmount;
    
    /** 毛利 */
    @Excel(name="毛利",width=15,type=4)
    @Schema(description = "毛利", example = "0.00")
    private java.math.BigDecimal profit;
    
    /** 支付方式 */
    @Excel(name="支付方式",width=15,dicCode="xc_payment_method")
    @Schema(description = "支付方式")
    private java.lang.String paymentMethod;
    
    /** 销售时间 */
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name="销售时间",width=20,format="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "销售时间")
    private Date saleTime;
}