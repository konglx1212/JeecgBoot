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
 * @Description: 小吃店日报汇总表
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version:V1.0
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description="小吃店日报汇总")
@TableName("xc_daily_summary")
public class XcDailySummary extends JeecgEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    
    /** 汇总日期 */
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Excel(name="汇总日期",width=15,format="yyyy-MM-dd")
    @Schema(description = "汇总日期")
    private Date summaryDate;
    
    /** 销售总额 */
    @Excel(name="销售总额",width=15,type=4)
    @Schema(description = "销售总额", example = "0.00")
    private java.math.BigDecimal totalSales;
    
    /** 总毛利 */
    @Excel(name="总毛利",width=15,type=4)
    @Schema(description = "总毛利", example = "0.00")
    private java.math.BigDecimal totalProfit;
    
    /** 销售总数量 */
    @Excel(name="销售总数量",width=15,type=1)
    @Schema(description = "销售总数量", example = "0")
    private java.lang.Integer totalCount;
    
    /** 热销商品 */
    @Excel(name="热销商品",width=20)
    @Schema(description = "热销商品")
    private java.lang.String bestSellingGoods;
}