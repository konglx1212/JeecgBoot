package org.jeecg.modules.demo.xiaochi.entity;

import java.io.Serializable;

import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 小吃店商品表
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version:V1.0
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description="小吃店商品")
@TableName("xc_goods")
public class XcGoods extends JeecgEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    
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
    
    /** 商品描述 */
    @Excel(name="商品描述",width=30)
    @Schema(description = "商品描述")
    private java.lang.String description;
}
